// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ChangeGatewaySpecRequest extends TeaModel {
    /**
     * <p>The target specification must be an exclusive API gateway specification available for the current site and billing method. The system determines whether to upgrade or downgrade based on the capacity difference between the current and target specifications.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>apigw.small.x2</p>
     */
    @NameInMap("spec")
    public String spec;

    public static ChangeGatewaySpecRequest build(java.util.Map<String, ?> map) throws Exception {
        ChangeGatewaySpecRequest self = new ChangeGatewaySpecRequest();
        return TeaModel.build(map, self);
    }

    public ChangeGatewaySpecRequest setSpec(String spec) {
        this.spec = spec;
        return this;
    }
    public String getSpec() {
        return this.spec;
    }

}
