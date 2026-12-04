// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class AddImageRequest extends TeaModel {
    /**
     * <p>The JSON request body. The namespace, repository, and version parameters specify the image namespace, repository, and version tag, respectively. For Enterprise Edition images, you must specify imageInstance. You can set vpcId, vSwitchId, and securityGroupId based on your access requirements. The comment parameter is used to add remarks.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;namespace&quot;:&quot;example_namespace&quot;,&quot;repository&quot;:&quot;example_python&quot;,&quot;version&quot;:&quot;1.0&quot;,&quot;comment&quot;:&quot;Python data processing environment&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The name of the image.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example_python_image</p>
     */
    @NameInMap("name")
    public String name;

    public static AddImageRequest build(java.util.Map<String, ?> map) throws Exception {
        AddImageRequest self = new AddImageRequest();
        return TeaModel.build(map, self);
    }

    public AddImageRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public AddImageRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
