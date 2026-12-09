// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobDatasetConfig extends TeaModel {
    /**
     * <p>The name of the dataset, which must be unique within the Datasets list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gsm8k</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The absolute path of the dataset in the worker container. The path can point to a directory or a file, and can be located in a DataSources mount directory or preset in the image.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/mnt/input/gsm8k</p>
     */
    @NameInMap("Path")
    public String path;

    public static RLJobDatasetConfig build(java.util.Map<String, ?> map) throws Exception {
        RLJobDatasetConfig self = new RLJobDatasetConfig();
        return TeaModel.build(map, self);
    }

    public RLJobDatasetConfig setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public RLJobDatasetConfig setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

}
