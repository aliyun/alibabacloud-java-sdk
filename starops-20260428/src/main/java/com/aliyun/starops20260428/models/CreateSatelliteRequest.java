// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateSatelliteRequest extends TeaModel {
    /**
     * <p>The description of the environment agent. It cannot exceed 1,024 bytes in length and does not support 4-byte characters such as emojis. Default value: an empty string.</p>
     * 
     * <strong>example:</strong>
     * <p>Environment agent in the production network</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the environment agent. It cannot be empty or contain only whitespace characters. It cannot exceed 256 bytes in length and does not support 4-byte characters such as emojis.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-network</p>
     */
    @NameInMap("satelliteName")
    public String satelliteName;

    public static CreateSatelliteRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSatelliteRequest self = new CreateSatelliteRequest();
        return TeaModel.build(map, self);
    }

    public CreateSatelliteRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateSatelliteRequest setSatelliteName(String satelliteName) {
        this.satelliteName = satelliteName;
        return this;
    }
    public String getSatelliteName() {
        return this.satelliteName;
    }

}
