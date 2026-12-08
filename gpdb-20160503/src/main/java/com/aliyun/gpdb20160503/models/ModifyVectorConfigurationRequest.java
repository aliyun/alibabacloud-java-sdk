// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class ModifyVectorConfigurationRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the IDs of all AnalyticDB for PostgreSQL instances in a specific region.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>gp-bp12ga6v69h86****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>Specifies whether to enable the vector engine optimization configuration. Valid values:</p>
     * <ul>
     * <li><strong>enabled</strong>: Enables vector engine optimization.</li>
     * <li><strong>disabled</strong>: Disables vector engine optimization.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>For mainstream analytics, data warehouse, and real-time data warehouse scenarios, <strong>do not enable</strong> vector engine optimization.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>For users who use the vector analysis engine for AIGC and vector retrieval scenarios, <strong>enable</strong> vector engine optimization.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("VectorConfigurationStatus")
    public String vectorConfigurationStatus;

    public static ModifyVectorConfigurationRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyVectorConfigurationRequest self = new ModifyVectorConfigurationRequest();
        return TeaModel.build(map, self);
    }

    public ModifyVectorConfigurationRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyVectorConfigurationRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyVectorConfigurationRequest setVectorConfigurationStatus(String vectorConfigurationStatus) {
        this.vectorConfigurationStatus = vectorConfigurationStatus;
        return this;
    }
    public String getVectorConfigurationStatus() {
        return this.vectorConfigurationStatus;
    }

}
