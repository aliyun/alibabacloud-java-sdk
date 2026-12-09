// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateVpcConnectionRequest extends TeaModel {
    /**
     * <p>The description of the network connectivity.</p>
     * 
     * <strong>example:</strong>
     * <p>connection1</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the network connectivity.</p>
     * 
     * <strong>example:</strong>
     * <p>connection1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The VPC ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-xxx</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static CreateVpcConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcConnectionRequest self = new CreateVpcConnectionRequest();
        return TeaModel.build(map, self);
    }

    public CreateVpcConnectionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateVpcConnectionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateVpcConnectionRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
