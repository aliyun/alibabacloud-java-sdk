// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CheckHadoopNetConnectionRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <ol>
     * <li>You must specify either DataSourceId or EmrInstanceId as input. Otherwise, an error is returned.</li>
     * <li>If both parameters are specified, EmrInstanceId takes precedence.</li>
     * <li>If the data source specified by DataSourceId is a self-managed Hadoop cluster, an error is returned.</li>
     * </ol>
     * 
     * <strong>example:</strong>
     * <p>126</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>The EMR instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c-xxx</p>
     */
    @NameInMap("EmrInstanceId")
    public String emrInstanceId;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static CheckHadoopNetConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckHadoopNetConnectionRequest self = new CheckHadoopNetConnectionRequest();
        return TeaModel.build(map, self);
    }

    public CheckHadoopNetConnectionRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CheckHadoopNetConnectionRequest setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public CheckHadoopNetConnectionRequest setEmrInstanceId(String emrInstanceId) {
        this.emrInstanceId = emrInstanceId;
        return this;
    }
    public String getEmrInstanceId() {
        return this.emrInstanceId;
    }

    public CheckHadoopNetConnectionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
