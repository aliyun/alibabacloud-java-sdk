// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class AlterDatabaseResponseBody extends TeaModel {
    /**
     * <p>The list of missing items.</p>
     */
    @NameInMap("missing")
    public java.util.List<String> missing;

    /**
     * <p>The list of removals.</p>
     */
    @NameInMap("removed")
    public java.util.List<String> removed;

    /**
     * <p>The list of updates.</p>
     */
    @NameInMap("updated")
    public java.util.List<String> updated;

    public static AlterDatabaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AlterDatabaseResponseBody self = new AlterDatabaseResponseBody();
        return TeaModel.build(map, self);
    }

    public AlterDatabaseResponseBody setMissing(java.util.List<String> missing) {
        this.missing = missing;
        return this;
    }
    public java.util.List<String> getMissing() {
        return this.missing;
    }

    public AlterDatabaseResponseBody setRemoved(java.util.List<String> removed) {
        this.removed = removed;
        return this;
    }
    public java.util.List<String> getRemoved() {
        return this.removed;
    }

    public AlterDatabaseResponseBody setUpdated(java.util.List<String> updated) {
        this.updated = updated;
        return this;
    }
    public java.util.List<String> getUpdated() {
        return this.updated;
    }

}
