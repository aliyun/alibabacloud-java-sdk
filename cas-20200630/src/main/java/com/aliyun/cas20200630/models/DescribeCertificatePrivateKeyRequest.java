// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200630.models;

import com.aliyun.tea.*;

public class DescribeCertificatePrivateKeyRequest extends TeaModel {
    /**
     * <p>The password used to encrypt the private key. It can contain uppercase letters, lowercase letters, digits, and special characters such as <code>,</code>, <code>.</code>, <code>+</code>, <code>-</code>, <code>_</code>, and <code>#</code>. The maximum length is 32 bytes.</p>
     * <blockquote>
     * <p>Warning:  Remember the password that you specify. You will need this password to decrypt the private key in encrypted format. If you forget the password, you cannot decrypt the private key obtained in this call, and you must call this operation again.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>!Demo@WS3ed</p>
     */
    @NameInMap("EncryptedCode")
    public String encryptedCode;

    /**
     * <p>The unique identifier of the client certificate or server certificate whose private key you want to retrieve.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/465990.html">ListClientCertificate</a> operation to query the unique identifiers of all client and server certificates.</p>
     * </blockquote>
     * <p>END_ENTITY certificates are not supported by this operation. If you pass the identifier of an END_ENTITY certificate, NotFound is returned.
     * The private keys of some CLIENT or SERVER certificates cannot be exported due to isolation policies. In this case, OperationDenied.NotSupport is returned. We recommend that you filter out END_ENTITY certificates based on the CertificateType parameter in the response of the ListClientCertificate operation before you call this operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bc37133bb7ed68c7938d928fd26d****</p>
     */
    @NameInMap("Identifier")
    public String identifier;

    /**
     * <p>The ID of the resource group to which the certificate belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeCertificatePrivateKeyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCertificatePrivateKeyRequest self = new DescribeCertificatePrivateKeyRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCertificatePrivateKeyRequest setEncryptedCode(String encryptedCode) {
        this.encryptedCode = encryptedCode;
        return this;
    }
    public String getEncryptedCode() {
        return this.encryptedCode;
    }

    public DescribeCertificatePrivateKeyRequest setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public DescribeCertificatePrivateKeyRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
