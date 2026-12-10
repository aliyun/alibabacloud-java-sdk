// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetLogviewTableDownloadUrlRequest extends TeaModel {
    /**
     * <p>The JSON string of extended parameters. Both keys and values are strings. You can use the version key to specify the version of the LogView table data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;version&quot;:&quot;detail&quot;}</p>
     */
    @NameInMap("extendParams")
    public String extendParams;

    /**
     * <p>Specifies whether to generate a VPC download URL. A value of true indicates that a VPC endpoint is used. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("useVpcEndpoint")
    public Boolean useVpcEndpoint;

    public static GetLogviewTableDownloadUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLogviewTableDownloadUrlRequest self = new GetLogviewTableDownloadUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetLogviewTableDownloadUrlRequest setExtendParams(String extendParams) {
        this.extendParams = extendParams;
        return this;
    }
    public String getExtendParams() {
        return this.extendParams;
    }

    public GetLogviewTableDownloadUrlRequest setUseVpcEndpoint(Boolean useVpcEndpoint) {
        this.useVpcEndpoint = useVpcEndpoint;
        return this;
    }
    public Boolean getUseVpcEndpoint() {
        return this.useVpcEndpoint;
    }

}
