// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateSatelliteRequest extends TeaModel {
    /**
     * <p>The new description. If this parameter is not passed, the original value is retained. If an empty string is passed, the description is cleared. It cannot exceed 1,024 bytes in size and does not support 4-byte characters such as emojis.</p>
     * 
     * <strong>example:</strong>
     * <p>Environment agent in the production network</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The new name of the environment agent. If this parameter is not passed, the original value is retained. If this parameter is passed, it cannot be empty or contain only whitespace characters, cannot exceed 256 bytes in size, and does not support 4-byte characters such as emojis.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-network</p>
     */
    @NameInMap("satelliteName")
    public String satelliteName;

    public static UpdateSatelliteRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSatelliteRequest self = new UpdateSatelliteRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSatelliteRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateSatelliteRequest setSatelliteName(String satelliteName) {
        this.satelliteName = satelliteName;
        return this;
    }
    public String getSatelliteName() {
        return this.satelliteName;
    }

}
