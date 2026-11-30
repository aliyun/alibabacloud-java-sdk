// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetDeploymentsByIpRequest extends TeaModel {
    /**
     * <p>The destination IP address, which is used to match the destination write address of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>10.100.2.200</p>
     */
    @NameInMap("dstIp")
    public String dstIp;

    /**
     * <p>The destination port, which is used together with dstIp.</p>
     * 
     * <strong>example:</strong>
     * <p>9092</p>
     */
    @NameInMap("dstPort")
    public String dstPort;

    /**
     * <p>Specifies whether to ignore the job summary information in the response and return only the deployment job information to improve performance.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ignoreJobSummary")
    public Boolean ignoreJobSummary;

    /**
     * <p>Specifies whether to ignore the resource configuration information to reduce the response size.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ignoreResourceSetting")
    public Boolean ignoreResourceSetting;

    /**
     * <p>The source IP address, which is used to match the input source address of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.1.100</p>
     */
    @NameInMap("srcIp")
    public String srcIp;

    /**
     * <p>The source port, which is used together with srcIp for an exact match of the connection.</p>
     * 
     * <strong>example:</strong>
     * <p>54321</p>
     */
    @NameInMap("srcPort")
    public String srcPort;

    public static GetDeploymentsByIpRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDeploymentsByIpRequest self = new GetDeploymentsByIpRequest();
        return TeaModel.build(map, self);
    }

    public GetDeploymentsByIpRequest setDstIp(String dstIp) {
        this.dstIp = dstIp;
        return this;
    }
    public String getDstIp() {
        return this.dstIp;
    }

    public GetDeploymentsByIpRequest setDstPort(String dstPort) {
        this.dstPort = dstPort;
        return this;
    }
    public String getDstPort() {
        return this.dstPort;
    }

    public GetDeploymentsByIpRequest setIgnoreJobSummary(Boolean ignoreJobSummary) {
        this.ignoreJobSummary = ignoreJobSummary;
        return this;
    }
    public Boolean getIgnoreJobSummary() {
        return this.ignoreJobSummary;
    }

    public GetDeploymentsByIpRequest setIgnoreResourceSetting(Boolean ignoreResourceSetting) {
        this.ignoreResourceSetting = ignoreResourceSetting;
        return this;
    }
    public Boolean getIgnoreResourceSetting() {
        return this.ignoreResourceSetting;
    }

    public GetDeploymentsByIpRequest setSrcIp(String srcIp) {
        this.srcIp = srcIp;
        return this;
    }
    public String getSrcIp() {
        return this.srcIp;
    }

    public GetDeploymentsByIpRequest setSrcPort(String srcPort) {
        this.srcPort = srcPort;
        return this;
    }
    public String getSrcPort() {
        return this.srcPort;
    }

}
