package com.example.skynews.data.api.dto

import kotlinx.serialization.Serializable
import nl.adaptivity.xmlutil.serialization.XmlChildrenName
import nl.adaptivity.xmlutil.serialization.XmlElement
import nl.adaptivity.xmlutil.serialization.XmlSerialName
import nl.adaptivity.xmlutil.serialization.XmlValue

private const val MEDIA_NS = "http://search.yahoo.com/mrss/"

@Serializable
@XmlSerialName("rss")
data class RssFeedResponse(
    @XmlElement(false) val version: String? = null,
    @XmlSerialName("channel") val channel: RssChannel? = null
)

@Serializable
@XmlSerialName("channel")
data class RssChannel(
    val title: String? = null,
    val link: String? = null,
    val image: RssImage? = null,
    val description: String? = null,
    val language: String? = null,
    val copyright: String? = null,
    val lastBuildDate: String? = null,
    val category: String? = null,
    val ttl: Int? = null,
    @XmlSerialName("item") val items: List<RssItem> = emptyList()
)

@Serializable
@XmlSerialName("image")
data class RssImage(
    val title: String? = null,
    val url: String? = null,
    val link: String? = null
)

@Serializable
@XmlSerialName("item")
data class RssItem(
    val title: String? = null,
    val link: String? = null,
    val description: String? = null,
    @XmlSerialName("pubDate") val pubDate: String? = null,
    val guid: String? = null,
    val enclosure: RssEnclosure? = null,
    @XmlSerialName("description", MEDIA_NS, "media") val mediaDescription: MediaDescription? = null,
    @XmlSerialName("thumbnail", MEDIA_NS, "media") val mediaThumbnail: MediaThumbnail? = null,
    @XmlSerialName("content", MEDIA_NS, "media") val mediaContent: MediaContent? = null
)

@Serializable
@XmlSerialName("enclosure")
data class RssEnclosure(
    @XmlElement(false) val url: String? = null,
    @XmlElement(false) val length: Long? = null,
    @XmlElement(false) val type: String? = null
)

@Serializable
@XmlSerialName("description", MEDIA_NS, "media")
data class MediaDescription(
    @XmlElement(false) val type: String? = null,
    @XmlValue(true) val value: String? = null
)

@Serializable
@XmlSerialName("thumbnail", MEDIA_NS, "media")
data class MediaThumbnail(
    @XmlElement(false) val url: String? = null,
    @XmlElement(false) val width: Int? = null,
    @XmlElement(false) val height: Int? = null
)

@Serializable
@XmlSerialName("content", MEDIA_NS, "media")
data class MediaContent(
    @XmlElement(false) val url: String? = null,
    @XmlElement(false) val type: String? = null
)