// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobCheckpointConfig extends TeaModel {
    /**
     * <p>The absolute path in the working container, which must be located in a read/write data source mount directory.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/mnt/output</p>
     */
    @NameInMap("Path")
    public String path;

    /**
     * <p>The checkpoint save interval. A value of -1 disables this feature, and a positive integer specifies that a checkpoint is saved every N training steps.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("SaveIntervalSteps")
    public Integer saveIntervalSteps;

    public static RLJobCheckpointConfig build(java.util.Map<String, ?> map) throws Exception {
        RLJobCheckpointConfig self = new RLJobCheckpointConfig();
        return TeaModel.build(map, self);
    }

    public RLJobCheckpointConfig setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public RLJobCheckpointConfig setSaveIntervalSteps(Integer saveIntervalSteps) {
        this.saveIntervalSteps = saveIntervalSteps;
        return this;
    }
    public Integer getSaveIntervalSteps() {
        return this.saveIntervalSteps;
    }

}
