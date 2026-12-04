// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateNetworkLinkRequest extends TeaModel {
    /**
     * <p>The JSON request body. The name parameter specifies the connection name, type specifies the connection type, region specifies the region ID, and vpcId specifies the VPC ID. For the PASSTHROUGH type, provide passthroughProperties (vSwitchId and securityGroup). For the REVERSEACCESS type, provide reverseaccessProperties (target and zoneId).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;example_link&quot;,&quot;type&quot;:&quot;PASSTHROUGH&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;,&quot;vpcId&quot;:&quot;vpc-example&quot;,&quot;passthroughProperties&quot;:{&quot;vSwitchId&quot;:&quot;vsw-example&quot;,&quot;securityGroup&quot;:&quot;sg-example&quot;}}</p>
     */
    @NameInMap("body")
    public String body;

    public static CreateNetworkLinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkLinkRequest self = new CreateNetworkLinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateNetworkLinkRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}
