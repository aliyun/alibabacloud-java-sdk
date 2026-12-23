// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAssetColumn extends TeaModel {
    /**
     * <p>源表中的字段名称。</p>
     * 
     * <strong>example:</strong>
     * <p>user_id</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>源表字段的数据类型字符串（例如 STRING、BIGINT、INT、DOUBLE 等）。</p>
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
