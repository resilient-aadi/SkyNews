package com.example.skynews.util

import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import java.lang.reflect.Type
import kotlinx.serialization.serializer
import nl.adaptivity.xmlutil.serialization.XML

class XmlConverterFactory(private val xml: XML) : Converter.Factory() {

    override fun responseBodyConverter(
        type: Type,
        annotations: Array<out Annotation>,
        retrofit: Retrofit
    ): Converter<ResponseBody, *>? {
        val serializer = xml.serializersModule.serializer(type)
        return Converter<ResponseBody, Any> { body ->
            body.use { xml.decodeFromString(serializer, it.string()) }
        }
    }
}

val skyXml = XML {
    defaultPolicy {
        ignoreUnknownChildren() // skips <atom:link> and other tags not in the model
    }
}