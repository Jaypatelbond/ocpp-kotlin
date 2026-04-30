package com.ocpp.core.soap

data class SoapEnvelope(
    val header: SoapHeader?,
    val body: SoapBody
)

data class SoapHeader(
    val messageId: String,
    val chargePointId: String,
    val toUrl: String,
    val action: String
)

data class SoapBody(
    val action: String,
    val payloadXml: String
)
