// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class AddDataSourceRequest extends TeaModel {
    /**
     * <p>The ID of the client group used to access the data source.</p>
     * 
     * <strong>example:</strong>
     * <p>cl-0004i0nlngorvgjpl7ck</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The connection information of the data source, which describes how to access the data source. Examples:</p>
     * <ul>
     * <li>On-premises NAS data source:
     * {
     *   &quot;dataServerAddresses&quot;: [
     *   {
     *       &quot;host&quot;: &quot;123.123.123.123&quot;,
     *       &quot;port&quot;: &quot;8080&quot;
     *   }
     *   ],
     *   &quot;sharePath&quot;: &quot;/share&quot;,
     *   &quot;mountOptions&quot;: &quot;vers=3&quot;,
     *   &quot;fileSystemType&quot;: &quot;nfs&quot;
     * }</li>
     * <li>CPFS for AI data source:
     * {&quot;vpcMountTarget&quot;:&quot;cpfs-010wn***wy-vpc-ta***8.cn-shanghai.cpfs.aliyuncs.com&quot;,&quot;sharePath&quot;:&quot;/&quot;}</li>
     * <li>Other large-scale file system data source:
     * {&quot;path&quot;:&quot;/mnt&quot;}</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;dataServerAddresses&quot;: [
     *         {
     *             &quot;host&quot;: &quot;123.123.123.123&quot;,
     *             &quot;port&quot;: &quot;8080&quot;
     *         }
     *     ],
     *     &quot;sharePath&quot;: &quot;/share&quot;,
     *     &quot;mountOptions&quot;: &quot;vers=3&quot;,
     *     &quot;fileSystemType&quot;: &quot;nfs&quot;
     * }</p>
     */
    @NameInMap("ConnectionInfo")
    public String connectionInfo;

    /**
     * <p>The access credential for the data source. This parameter is required for on-premises NAS data sources that use the SMB protocol, OSS protocol-compatible data sources, and S3 protocol-compatible data sources. Examples:</p>
     * <ul>
     * <li>On-premises NAS data source (SMB protocol):
     * {
     *   &quot;mountUsername&quot;: &quot;*****&quot;,
     *   &quot;mountPassword&quot;: &quot;*****&quot;
     * }</li>
     * <li>OSS protocol-compatible data source or S3 protocol-compatible data source:
     * {
     *   &quot;accessKeyId&quot;: &quot;*****&quot;,
     *   &quot;accessKeySecret&quot;: &quot;*****&quot;
     * }</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;mountUsername&quot;: &quot;<em><strong><strong>&quot;,
     *     &quot;mountPassword&quot;: &quot;</strong></strong></em>&quot;
     * }</p>
     */
    @NameInMap("Credential")
    public String credential;

    /**
     * <p>The name of the data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyLocalNas</p>
     */
    @NameInMap("DataSourceName")
    public String dataSourceName;

    /**
     * <p>The type of the data source.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>COMMON_NAS</p>
     */
    @NameInMap("DataSourceType")
    public String dataSourceType;

    /**
     * <p>The filter that specifies the files to be excluded. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/home/alice/log&quot;]</p>
     */
    @NameInMap("Exclude")
    public String exclude;

    /**
     * <p>The filter that specifies the files to be included. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;/home/alice&quot;, &quot;/home/bob&quot;]</p>
     */
    @NameInMap("Include")
    public String include;

    /**
     * <p>The index level. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios. Valid values:</p>
     * <ul>
     * <li>OFF: No index is created.</li>
     * <li>META: metadata index</li>
     * <li>ALL: full-text index (deprecated)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>META</p>
     */
    @NameInMap("IndexLevel")
    public String indexLevel;

    /**
     * <p>The data source analysis options. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Options")
    public String options;

    /**
     * <p>The list of paths for data source analysis. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
     */
    @NameInMap("Path")
    public java.util.List<String> path;

    /**
     * <p>The execution cycle. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios. Format: I{startTime}{interval}. This indicates that a task is executed at an interval of {interval} starting from {startTime}. startTime: the start time, which is a UNIX timestamp in seconds. interval: an ISO 8601 time interval. For example, PT1H indicates an interval of one hour, and P1D indicates an interval of one day.</p>
     * 
     * <strong>example:</strong>
     * <p>I|1729493847|P1D</p>
     */
    @NameInMap("Schedule")
    public String schedule;

    /**
     * <p>The throttling limit. This parameter is used only for data source analysis in the archiving feature. Do not use this parameter in other scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>6:21:10240</p>
     */
    @NameInMap("SpeedLimit")
    public String speedLimit;

    public static AddDataSourceRequest build(java.util.Map<String, ?> map) throws Exception {
        AddDataSourceRequest self = new AddDataSourceRequest();
        return TeaModel.build(map, self);
    }

    public AddDataSourceRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public AddDataSourceRequest setConnectionInfo(String connectionInfo) {
        this.connectionInfo = connectionInfo;
        return this;
    }
    public String getConnectionInfo() {
        return this.connectionInfo;
    }

    public AddDataSourceRequest setCredential(String credential) {
        this.credential = credential;
        return this;
    }
    public String getCredential() {
        return this.credential;
    }

    public AddDataSourceRequest setDataSourceName(String dataSourceName) {
        this.dataSourceName = dataSourceName;
        return this;
    }
    public String getDataSourceName() {
        return this.dataSourceName;
    }

    public AddDataSourceRequest setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
        return this;
    }
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public AddDataSourceRequest setExclude(String exclude) {
        this.exclude = exclude;
        return this;
    }
    public String getExclude() {
        return this.exclude;
    }

    public AddDataSourceRequest setInclude(String include) {
        this.include = include;
        return this;
    }
    public String getInclude() {
        return this.include;
    }

    public AddDataSourceRequest setIndexLevel(String indexLevel) {
        this.indexLevel = indexLevel;
        return this;
    }
    public String getIndexLevel() {
        return this.indexLevel;
    }

    public AddDataSourceRequest setOptions(String options) {
        this.options = options;
        return this;
    }
    public String getOptions() {
        return this.options;
    }

    public AddDataSourceRequest setPath(java.util.List<String> path) {
        this.path = path;
        return this;
    }
    public java.util.List<String> getPath() {
        return this.path;
    }

    public AddDataSourceRequest setSchedule(String schedule) {
        this.schedule = schedule;
        return this;
    }
    public String getSchedule() {
        return this.schedule;
    }

    public AddDataSourceRequest setSpeedLimit(String speedLimit) {
        this.speedLimit = speedLimit;
        return this;
    }
    public String getSpeedLimit() {
        return this.speedLimit;
    }

}
