// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class AddNisTrafficAnalyzerDataMappingRequest extends TeaModel {
    /**
     * <p>待关联的数据源 ID。业务必填。TrFlowlog 和 VpcFlowlog 填写流日志 ID，不能填写转发路由器、VPC 或交换机 ID；CbwpMetric 填写共享带宽实例 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>fl-bp1example****</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>数据源所属账号 ID，使用数字字符串。当前账号接入可不传；该参数不提供跨账号访问授权。</p>
     * 
     * <strong>example:</strong>
     * <p>190681413861****</p>
     */
    @NameInMap("DataSourceOwnerId")
    public String dataSourceOwnerId;

    /**
     * <p>数据源所在的地域 ID。业务必填。请填写数据源的实际地域，且该地域需支持所选类型的数据源接入。</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("DataSourceRegionId")
    public String dataSourceRegionId;

    /**
     * <p>业务必填。数据源类型，区分大小写。</p>
     * <ul>
     * <li><code>TrFlowlog</code>：转发路由器流日志。</li>
     * <li><code>VpcFlowlog</code>：VPC 流日志。</li>
     * <li><code>CbwpMetric</code>：共享带宽指标数据。</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>VpcFlowlog</p>
     */
    @NameInMap("DataSourceType")
    public String dataSourceType;

    /**
     * <p>是否只校验请求。</p>
     * <ul>
     * <li><code>true</code>：校验参数、资源归属和接入条件，不创建映射；校验通过返回错误码 <code>DryRunOperation</code>。</li>
     * <li><code>false</code> 或不传：执行添加。</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>数据源映射的名称，用于识别该关联。</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-flowlog-main</p>
     */
    @NameInMap("MappingName")
    public String mappingName;

    /**
     * <p>流量分析器 ID。业务必填，不能省略。分析器需属于当前调用账号且处于允许添加数据源的状态。</p>
     * 
     * <strong>example:</strong>
     * <p>nta-e821ed6cdb504a4e****</p>
     */
    @NameInMap("TrafficAnalyzerId")
    public String trafficAnalyzerId;

    public static AddNisTrafficAnalyzerDataMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        AddNisTrafficAnalyzerDataMappingRequest self = new AddNisTrafficAnalyzerDataMappingRequest();
        return TeaModel.build(map, self);
    }

    public AddNisTrafficAnalyzerDataMappingRequest setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public AddNisTrafficAnalyzerDataMappingRequest setDataSourceOwnerId(String dataSourceOwnerId) {
        this.dataSourceOwnerId = dataSourceOwnerId;
        return this;
    }
    public String getDataSourceOwnerId() {
        return this.dataSourceOwnerId;
    }

    public AddNisTrafficAnalyzerDataMappingRequest setDataSourceRegionId(String dataSourceRegionId) {
        this.dataSourceRegionId = dataSourceRegionId;
        return this;
    }
    public String getDataSourceRegionId() {
        return this.dataSourceRegionId;
    }

    public AddNisTrafficAnalyzerDataMappingRequest setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
        return this;
    }
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public AddNisTrafficAnalyzerDataMappingRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public AddNisTrafficAnalyzerDataMappingRequest setMappingName(String mappingName) {
        this.mappingName = mappingName;
        return this;
    }
    public String getMappingName() {
        return this.mappingName;
    }

    public AddNisTrafficAnalyzerDataMappingRequest setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

}
