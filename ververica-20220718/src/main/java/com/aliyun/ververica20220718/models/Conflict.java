// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class Conflict extends TeaModel {
    /**
     * <p>The content of the conflict file.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT id, name FROM source_table</p>
     */
    @NameInMap("conflictContent")
    public String conflictContent;

    /**
     * <p>The path of the conflict file.</p>
     * 
     * <strong>example:</strong>
     * <p>sql/my_job.sql</p>
     */
    @NameInMap("path")
    public String path;

    public static Conflict build(java.util.Map<String, ?> map) throws Exception {
        Conflict self = new Conflict();
        return TeaModel.build(map, self);
    }

    public Conflict setConflictContent(String conflictContent) {
        this.conflictContent = conflictContent;
        return this;
    }
    public String getConflictContent() {
        return this.conflictContent;
    }

    public Conflict setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

}
