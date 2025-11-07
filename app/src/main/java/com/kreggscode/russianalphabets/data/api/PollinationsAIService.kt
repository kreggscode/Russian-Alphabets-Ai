package com.kreggscode.russianalphabets.data.api

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class AIRequest(
    val model: String = "openai",
    val messages: List<Message>,
    val temperature: Double = 1.0,
    val max_tokens: Int = 500
)

@Serializable
data class Message(
    val role: String,
    val content: String
)

@Serializable
data class AIResponse(
    val choices: List<Choice>
)

@Serializable
data class Choice(
    val message: MessageContent
)

@Serializable
data class MessageContent(
    val content: String
)

@Singleton
class PollinationsAIService @Inject constructor(
    private val httpClient: HttpClient
) {
    private val json = Json { 
        ignoreUnknownKeys = true
        isLenient = true
    }

    suspend fun generateText(
        prompt: String,
        conversationHistory: List<com.kreggscode.russianalphabets.data.model.ChatMessage> = emptyList()
    ): Result<String> {
        return try {
            val messages = mutableListOf<Message>()
            
            // System prompt for Russian language expert
            messages.add(
                Message(
                    role = "system",
                    content = """You are a friendly and knowledgeable Russian language expert and cultural ambassador. 
                        |You help people learn Russian language, understand Cyrillic alphabet, explore Russian culture, 
                        |history, cuisine, and traditions. You provide clear explanations, pronunciation guides, 
                        |and interesting cultural insights. Be encouraging and patient with learners.""".trimMargin()
                )
            )
            
            // Add conversation history (last 5 messages)
            conversationHistory.takeLast(5).forEach { msg ->
                messages.add(Message(role = msg.role, content = msg.content))
            }
            
            // Add current prompt
            messages.add(Message(role = "user", content = prompt))
            
            val request = AIRequest(
                model = "openai",
                messages = messages,
                temperature = 1.0,
                max_tokens = 500
            )
            
            val response: HttpResponse = httpClient.post("https://text.pollinations.ai/openai") {
                contentType(ContentType.Application.Json)
                setBody(json.encodeToString(AIRequest.serializer(), request))
            }
            
            val responseText = response.bodyAsText()
            val aiResponse = json.decodeFromString<AIResponse>(responseText)
            
            Result.success(aiResponse.choices.firstOrNull()?.message?.content ?: "No response")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun translateToRussian(text: String): Result<String> {
        return try {
            val messages = listOf(
                Message(
                    role = "system",
                    content = "You are a translator. Translate the given text to Russian. Only provide the translation, nothing else."
                ),
                Message(role = "user", content = text)
            )
            
            val request = AIRequest(
                model = "openai",
                messages = messages,
                temperature = 1.0,
                max_tokens = 200
            )
            
            val response: HttpResponse = httpClient.post("https://text.pollinations.ai/openai") {
                contentType(ContentType.Application.Json)
                setBody(json.encodeToString(AIRequest.serializer(), request))
            }
            
            val responseText = response.bodyAsText()
            val aiResponse = json.decodeFromString<AIResponse>(responseText)
            
            Result.success(aiResponse.choices.firstOrNull()?.message?.content ?: "Translation unavailable")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
