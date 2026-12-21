// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetSamlIdpMetadataResponseBody extends TeaModel {
    /**
     * <p>The queried SAML IdP metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>&lt;EntityDescriptor ID********Descriptor&gt;</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The unique identifier of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetSamlIdpMetadataResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSamlIdpMetadataResponseBody self = new GetSamlIdpMetadataResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSamlIdpMetadataResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public GetSamlIdpMetadataResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
