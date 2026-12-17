// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class SetVodDomainSSLCertificateRequest extends TeaModel {
    /**
     * <p>The ID of the certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>12342707</p>
     */
    @NameInMap("CertId")
    public Long certId;

    /**
     * <p>The name of the certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>cert_name</p>
     */
    @NameInMap("CertName")
    public String certName;

    /**
     * <p>The region of the certificate. Valid values:</p>
     * <ul>
     * <li><strong>ap-southeast-1</strong> (Singapore)</li>
     * <li><strong>cn-hangzhou</strong> (Hangzhou)</li>
     * </ul>
     * <p>Default value: <strong>cn-hangzhou</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("CertRegion")
    public String certRegion;

    /**
     * <p>The type of the certificate. Valid values:</p>
     * <ul>
     * <li><strong>upload</strong>: an uploaded certificate.</li>
     * <li><strong>cas</strong>: a certificate from SSL Certificates Service.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cas</p>
     */
    @NameInMap("CertType")
    public String certType;

    /**
     * <p>The accelerated domain name for ApsaraVideo VOD.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>Specifies whether to deliver the certificate in a canary release environment. Valid values: <strong>staging</strong>: delivers the certificate in a canary release environment. If you do not specify this parameter or specify any other value, the certificate is delivered in the production environment.</p>
     * 
     * <strong>example:</strong>
     * <p>staging</p>
     */
    @NameInMap("Env")
    public String env;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The content of the private key. This parameter is not required if the certificate is disabled. If you configure a certificate, you must specify the private key content.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN PRIVATE KEY-----\nMIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQCTI3+RDPNXuToZ\nvOsti1KV907HoDttFIC8x9G0nGDpgmoIeh05b99JwH0c39VvSTxGGUfaT8fiBYyY\nWLN79x+5t0AZ3bXhh5yloOpnzGUPkyXtR3z9fYWmqHeR12e1EzNMVOzfTtygDVSr\n2XlaAk/9o7kPFVrVVXy5QVxip9mTsg3G1l2SYDAUmt+OVbCMEvFjUzfJCKjhWuhx\nTElp5KYJQJ9lxUlChNoBrnZ8XHAVal34vhepp9GzGq/ZpF4x0JtH****vDzhEh2B\ntHYahvSEYYrUvsMGf61GMt6grsLlzb76/Ftk4SlWlXMqsnRiCofucidMumCEfc3U\n4lzap2hZAgMBAAECggEAA6YLEySaMawQDOSWg9r7NakL6O8YHia2oQfG81a33/56\nBOMLT7nulGh7qcBCrYdoQVg95APbseb/kyUK8VlhzeQFiMaqzJCFccV9XozO2j2k\nwH8n8iy/SFBP47vO0GqNGHjYJVryJV1jQr4qMFFTnLdnPsChr53WsYzVfsRJBMyp\nQgk/iEWNnhqFkpeIAhtVN0CJkNNeFP3oYguNrK66+CnZdCCcx7fi7cdHL/dFgLrU\nEyoTNUz9HQLa2BzLiqQEPFrm/QYMjodI/fx9cfIBTeUy138PPvW/G0GTrJDvqFBM\n3QvbgfHdmOy+OAkQ5ymRV82OVee+BMcBIMkkx9o44QKBgQDHZOUraU1BAmBS8YpN\nOimIV3fKZwY9GTq3qr79ts5s7U0mc60CsS0PyMDIGgau19V3JFCgpnZ3KmDc7jTj\n9oGqSyjC8Y7bf6c76OUatzHjUWfLZbcmDvOwU3RQcYP1LUoVLSmmZnZZS8PlCyMH\nZnqWqnw302/n5NBVNTIcImK6OQKBgQC86ObjCipnLhbDVcDggxC4rqPyl8un4WkL\n5vQMCpuQnLLFDeNIWM3aOYalCC1kxbsNx4GrBAc1jgcX+v0q93bkzDoC5TFsjX2f\npinEqkk7qwyxPs2GysVqaK7aZ4tU/xzKVnE/sAI/d1H+yh3Mwxf8O+I5C3GCpKzq\nQMaDPGSfIQKBgG9HOLp8fxfb2qQPlw64eftUTU9RJeMtVF6yVPrFbfjOirL99b09\n4hcgA67pD3e+jqx6QOEXZZ/lr7881ZmvtfezEGGTbBXF7S/7Lvk06guiH9ocvxTn\nXUq3mH9Yirtm9iRRWyA5qKz3IrGOAJOdtqalKMQDJT32reoP0RJwgkbJAoGAV7kL\nZojU8f78AQ80Ns2GGUy3wzJsFvRclHNWBrVyUfACL/FoBrN+PAUUmlQ2yCHt39My\nSpjfRCZE8wTRRX+OzWZs1eVaUx9NI7LEmJe+1B91EGWqiRpmHCiqca89i2XAF9GW\nW02/bXtaLyfqOKir3axtO7Itrs4LoegchtqnmyECgYA26FQQ8O5QJ58IDkDwI2i2\nsMrn6/L/dvXefAOqWl4IdyH8liXxrPRZYxf0ETGr8CXtl/eCtJ3mAh+Zg4d6vrb4\n46zxQFpnxTc/Dd/D/xXFAHzQXQIfb9Y7GdkcX0zCsDtmMeAItLGRv1FkrFIqmEba\nP6YOYIQChNYsThsqCBeuPQ==\n-----END PRIVATE KEY-----</p>
     */
    @NameInMap("SSLPri")
    public String SSLPri;

    /**
     * <p>Specifies whether to enable the HTTPS certificate. Valid values:</p>
     * <ul>
     * <li><strong>on</strong>: enables the HTTPS certificate. When you set this parameter to on, you must also specify the certificate information. If you use your own certificate (CertType is set to <strong>upload</strong>), you must specify the certificate content in SSLPub, the private key in SSLPri, and the certificate name in CertName. If you use a certificate from SSL Certificates Service (CertType is set to <strong>cas</strong>), you must specify the certificate ID in CertId and the certificate name in CertName. If you enable the certificate but do not specify the certificate content, private key, or certificate name, the SSLPub.MissingParameter, SSLPri.MissingParameter, or CertName.MissingParameter error is returned.</li>
     * <li><strong>off</strong>: disables the HTTPS certificate. When you set this parameter to off, you do not need to specify the certificate content.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("SSLProtocol")
    public String SSLProtocol;

    /**
     * <p>The content of the security certificate. This parameter is not required if the certificate is disabled. If you configure a certificate, you must specify the certificate content.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----\nMIIDEDCCAfigAwIBAgIUOoPyVbbvlvQ4dw1dPCxDJAuwHBEwDQYJKoZIhvcNAQEL\nBQAwKDEUMBIGA1UEAwwLZXhhbXBsZS5jb20xEDAOBgNVBAoMB0V4YW1wbGUwHhcN\nMjYxMTE4MTEwOTA0WhcNMzYxMTE1MTEwOTA0WjAoMRQwEgYDVQQDDAtleGFtcGxl\nLmNvbTEQMA4GA1UECgwHRXhhbXBs****ASIwDQYJKoZIhvcNAQEBBQADggEPADCC\nAQoCggEBAJMjf5EM81e5Ohm86y2LUpX3TsegO20UgLzH0bScYOmCagh6HTlv30nA\nfRzf1W9JPEYZR9pPx+IFjJhYs3v3H7m3QBndteGHnKWg6mfMZQ+TJe1HfP19haao\nd5HXZ7UTM0xU7N9O3KANVKvZeVoCT/2juQ8VWtVVfLlBXGKn2ZOyDcbWXZJgMBSa\n345VsIwS8WNTN8kIqOFa6HFMSWnkpglAn2XFSUKE2gGudnxccBVqXfi+F6mn0bMa\nr9mkXjHQm0eIKSC8POESHYG0dhqG9IRhitS+wwZ/rUYy3qCuwuXNvvr8W2ThKVaV\ncyqydGIKh+5yJ0y6YIR9zdTiXNqnaFkCAwEAAaMyMDAwHQYDVR0OBBYEFDQCEckK\n4CKhjrDZX0ufCJec4QBWMA8GA1UdEwEB/wQFMAMBAf8wDQYJKoZIhvcNAQELBQAD\nggEBAGXCLfIQZ2BOtUMaY1qEbhXY6ht1H98+Cs8ysZA81XTIDVdLcFVVP5SwR5VB\nC1rjPsI1ymhTQufxbcucjU/L8BtNUFFDco4yB3JzoYRzzx+MNq5JpfWCi33YmfG9\nDPlLQRUMnS6cJzJVTd55+BFs89e4o7p+Y1tmNbX0pOucSGAkNfHsti9R6MMkKWUV\n27IDzYapeBGH3/ysEWyEGV8L8jkkrM4WxVpggPOjaOJhJ7qSZgG83UdykTfH/99F\nsC4keWOjDK3ODSxBG+deFlmc0twZRBLdJTi3VCLoghSc/zbbhejaMXBCQnzBf2pu\nnh4rPhWlJX1fL5rY161XV+a7cWQ=\n-----END CERTIFICATE-----</p>
     */
    @NameInMap("SSLPub")
    public String SSLPub;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static SetVodDomainSSLCertificateRequest build(java.util.Map<String, ?> map) throws Exception {
        SetVodDomainSSLCertificateRequest self = new SetVodDomainSSLCertificateRequest();
        return TeaModel.build(map, self);
    }

    public SetVodDomainSSLCertificateRequest setCertId(Long certId) {
        this.certId = certId;
        return this;
    }
    public Long getCertId() {
        return this.certId;
    }

    public SetVodDomainSSLCertificateRequest setCertName(String certName) {
        this.certName = certName;
        return this;
    }
    public String getCertName() {
        return this.certName;
    }

    public SetVodDomainSSLCertificateRequest setCertRegion(String certRegion) {
        this.certRegion = certRegion;
        return this;
    }
    public String getCertRegion() {
        return this.certRegion;
    }

    public SetVodDomainSSLCertificateRequest setCertType(String certType) {
        this.certType = certType;
        return this;
    }
    public String getCertType() {
        return this.certType;
    }

    public SetVodDomainSSLCertificateRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public SetVodDomainSSLCertificateRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public SetVodDomainSSLCertificateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SetVodDomainSSLCertificateRequest setSSLPri(String SSLPri) {
        this.SSLPri = SSLPri;
        return this;
    }
    public String getSSLPri() {
        return this.SSLPri;
    }

    public SetVodDomainSSLCertificateRequest setSSLProtocol(String SSLProtocol) {
        this.SSLProtocol = SSLProtocol;
        return this;
    }
    public String getSSLProtocol() {
        return this.SSLProtocol;
    }

    public SetVodDomainSSLCertificateRequest setSSLPub(String SSLPub) {
        this.SSLPub = SSLPub;
        return this;
    }
    public String getSSLPub() {
        return this.SSLPub;
    }

    public SetVodDomainSSLCertificateRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
