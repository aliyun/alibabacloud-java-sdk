// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAssetColumn extends TeaModel {
    /**
     * <p>The name of the field in the source table.</p>
     * 
     * <strong>example:</strong>
     * <p>user_id</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The data type string of the field in the source table, such as STRING, BIGINT, INT, or DOUBLE.</p>
     * 
     * <strong>example:</strong>
     * <p>STRING</p>
     */
    @NameInMap("type")
    public String type;

    public static CleanRoomAssetColumn build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomAssetColumn self = new CleanRoomAssetColumn();
        return TeaModel.build(map, self);
    }

    public CleanRoomAssetColumn setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CleanRoomAssetColumn setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
