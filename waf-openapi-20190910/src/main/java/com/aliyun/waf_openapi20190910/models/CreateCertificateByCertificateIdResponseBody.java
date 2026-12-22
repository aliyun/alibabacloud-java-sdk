// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class CreateCertificateByCertificateIdResponseBody extends TeaModel {
    /**
     * <p>The ID of the added certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>3384669</p>
     */
    @NameInMap("CertificateId")
    public Long certificateId;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateCertificateByCertificateIdResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateCertificateByCertificateIdResponseBody self = new CreateCertificateByCertificateIdResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateCertificateByCertificateIdResponseBody setCertificateId(Long certificateId) {
        this.certificateId = certificateId;
        return this;
    }
    public Long getCertificateId() {
        return this.certificateId;
    }

    public CreateCertificateByCertificateIdResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
