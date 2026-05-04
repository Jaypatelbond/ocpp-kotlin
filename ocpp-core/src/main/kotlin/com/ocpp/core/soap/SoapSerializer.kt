package com.ocpp.core.soap

class SoapSerializer {
    fun serializeToXml(envelope: SoapEnvelope): String {
        val headerXml = if (envelope.header != null) {
            """
            <s:Header>
                <wsa:MessageID>\${envelope.header.messageId}</wsa:MessageID>
                <wsa:To>\${envelope.header.toUrl}</wsa:To>
                <wsa:Action>\${envelope.header.action}</wsa:Action>
                <ocpp:chargeBoxIdentity>\${envelope.header.chargePointId}</ocpp:chargeBoxIdentity>
            </s:Header>
            """.trimIndent()
        } else ""

        return """
        <s:Envelope xmlns:s="http://www.w3.org/2003/05/soap-envelope"
                    xmlns:wsa="http://www.w3.org/2005/08/addressing"
                    xmlns:ocpp="urn://Ocpp/Cp/2012/06/"
                    xmlns:tns="urn://Ocpp/Cs/2012/06/">
            \$headerXml
            <s:Body>
                <tns:\${envelope.body.action}>
                    \${envelope.body.payloadXml}
                </tns:\${envelope.body.action}>
            </s:Body>
        </s:Envelope>
        """.trimIndent()
    }
}
