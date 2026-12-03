// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class DataDiffsValue extends TeaModel {
    /**
     * <p>The file path.</p>
     * 
     * <strong>example:</strong>
     * <p>sql/my_job.sql</p>
     */
    @NameInMap("path")
    public String path;

    /**
     * <p>The diff content.</p>
     * 
     * <strong>example:</strong>
     * <p>@@ -1 +1 @@
     * -SELECT * FROM source_table
     * +SELECT id, name FROM source_table</p>
     */
    @NameInMap("diff")
    public String diff;

    /**
     * <p>The original content.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT * FROM source_table</p>
     */
    @NameInMap("originalContent")
    public String originalContent;

    /**
     * <p>The changed content.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT id, name FROM source_table</p>
     */
    @NameInMap("changedContent")
    public String changedContent;

    public static DataDiffsValue build(java.util.Map<String, ?> map) throws Exception {
        DataDiffsValue self = new DataDiffsValue();
        return TeaModel.build(map, self);
    }

    public DataDiffsValue setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public DataDiffsValue setDiff(String diff) {
        this.diff = diff;
        return this;
    }
    public String getDiff() {
        return this.diff;
    }

    public DataDiffsValue setOriginalContent(String originalContent) {
        this.originalContent = originalContent;
        return this;
    }
    public String getOriginalContent() {
        return this.originalContent;
    }

    public DataDiffsValue setChangedContent(String changedContent) {
        this.changedContent = changedContent;
        return this;
    }
    public String getChangedContent() {
        return this.changedContent;
    }

}
