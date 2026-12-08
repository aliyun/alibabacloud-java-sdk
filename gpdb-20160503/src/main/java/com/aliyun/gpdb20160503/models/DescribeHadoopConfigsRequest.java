// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DescribeHadoopConfigsRequest extends TeaModel {
    /**
     * <p>The name of the configuration file. Valid values:</p>
     * <ul>
     * <li><p>hdfs-site: hdfs-site.xml file</p>
     * </li>
     * <li><p>core-site: core-site.xml file</p>
     * </li>
     * <li><p>yarn-site: yarn-site.xml file</p>
     * </li>
     * <li><p>mapred-site: mapred-site.xml file</p>
     * </li>
     * <li><p>hive-site: hive-site.xml file</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hdfs-site</p>
     */
    @NameInMap("ConfigName")
    public String configName;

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
     * <p>The EMR instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-xxx</p>
     */
    @NameInMap("EmrInstanceId")
    public String emrInstanceId;

    /**
     * <p>The region ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86912.html">DescribeRegions</a> operation to query available region IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DescribeHadoopConfigsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeHadoopConfigsRequest self = new DescribeHadoopConfigsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeHadoopConfigsRequest setConfigName(String configName) {
        this.configName = configName;
        return this;
    }
    public String getConfigName() {
        return this.configName;
    }

    public DescribeHadoopConfigsRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeHadoopConfigsRequest setEmrInstanceId(String emrInstanceId) {
        this.emrInstanceId = emrInstanceId;
        return this;
    }
    public String getEmrInstanceId() {
        return this.emrInstanceId;
    }

    public DescribeHadoopConfigsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
