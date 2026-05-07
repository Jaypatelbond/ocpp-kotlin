package com.ocpp.core.soap

import org.junit.Assert.assertTrue
import org.junit.Test

class SoapSerializerTest {
    @Test
    fun testSoapEnvelopeSerialization() {
        val header = SoapHeader("msg-123", "CP001", "ws://localhost", "BootNotification")
        val body = SoapBody("BootNotification", "<vendor>MyVendor</vendor>")
        val envelope = SoapEnvelope(header, body)
        
        val serializer = SoapSerializer()
        val xml = serializer.serializeToXml(envelope)
        
        assertTrue(xml.contains("<s:Envelope"))
        assertTrue(xml.contains("msg-123"))
        assertTrue(xml.contains("CP001"))
        assertTrue(xml.contains("MyVendor"))
    }
}
