// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateAutoMvProjectRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic materialized views. Default value: false, which indicates that automatic materialized views are disabled.</p>
     */
    @NameInMap("enable")
    public Boolean enable;

    /**
     * <p>The storage quota for automatic materialized views, in GB. If this parameter is omitted or set to -1, the existing quota is not adjusted.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("storageSize")
    public Long storageSize;

    public static UpdateAutoMvProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAutoMvProjectRequest self = new UpdateAutoMvProjectRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAutoMvProjectRequest setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public UpdateAutoMvProjectRequest setStorageSize(Long storageSize) {
        this.storageSize = storageSize;
        return this;
    }
    public Long getStorageSize() {
        return this.storageSize;
    }

}
