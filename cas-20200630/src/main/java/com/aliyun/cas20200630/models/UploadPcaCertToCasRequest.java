// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200630.models;

import com.aliyun.tea.*;

public class UploadPcaCertToCasRequest extends TeaModel {
    /**
     * <p>The primary key identity list to be synchronized to Certificate Service. Separate multiple IDs with commas (,).</p>
     * <p>Prerequisites: The values of Ids must be obtained by calling the ListClientCertificate operation. Use the Id field (integer/int64, the primary key ID of the certificate) in the CertificateList parameter of the response.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>59425,59426</p>
     */
    @NameInMap("Ids")
    public String ids;

    public static UploadPcaCertToCasRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadPcaCertToCasRequest self = new UploadPcaCertToCasRequest();
        return TeaModel.build(map, self);
    }

    public UploadPcaCertToCasRequest setIds(String ids) {
        this.ids = ids;
        return this;
    }
    public String getIds() {
        return this.ids;
    }

}
