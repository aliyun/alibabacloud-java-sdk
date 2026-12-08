// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class GetBranchSchemaRequest extends TeaModel {
    /**
     * <p>The branch ID, which uniquely identifies a Supabase branch.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>br-xxxx</p>
     */
    @NameInMap("BranchId")
    public String branchId;

    /**
     * <p>The database name. Schema queries are not supported for system databases such as postgres, template0, and template1.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>neondb</p>
     */
    @NameInMap("DBName")
    public String DBName;

    /**
     * <p>The Supabase project ID corresponding to the primary branch.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>spb-xxxx</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The region ID. This parameter is required when creating a primary branch. When creating a child branch, it inherits the region of the primary branch by default.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetBranchSchemaRequest build(java.util.Map<String, ?> map) throws Exception {
        GetBranchSchemaRequest self = new GetBranchSchemaRequest();
        return TeaModel.build(map, self);
    }

    public GetBranchSchemaRequest setBranchId(String branchId) {
        this.branchId = branchId;
        return this;
    }
    public String getBranchId() {
        return this.branchId;
    }

    public GetBranchSchemaRequest setDBName(String DBName) {
        this.DBName = DBName;
        return this;
    }
    public String getDBName() {
        return this.DBName;
    }

    public GetBranchSchemaRequest setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public GetBranchSchemaRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
