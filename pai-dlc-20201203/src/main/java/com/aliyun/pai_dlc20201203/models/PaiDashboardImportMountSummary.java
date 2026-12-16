// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboardImportMountSummary extends TeaModel {
    /**
     * <p>The number of read-only mounts.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>The publish status of the import configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>Published</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The types of mounted datasets.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;nas&quot;]</p>
     */
    @NameInMap("Types")
    public java.util.List<String> types;

    public static PaiDashboardImportMountSummary build(java.util.Map<String, ?> map) throws Exception {
        PaiDashboardImportMountSummary self = new PaiDashboardImportMountSummary();
        return TeaModel.build(map, self);
    }

    public PaiDashboardImportMountSummary setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public PaiDashboardImportMountSummary setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public PaiDashboardImportMountSummary setTypes(java.util.List<String> types) {
        this.types = types;
        return this;
    }
    public java.util.List<String> getTypes() {
        return this.types;
    }

}
