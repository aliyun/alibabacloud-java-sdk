// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.privatelink20200415.models;

import com.aliyun.tea.*;

public class EnableVpcEndpointConnectionRequest extends TeaModel {
    /**
     * <p>The bandwidth of the endpoint connection. Unit: Mbit/s.</p>
     * <blockquote>
     * <p>The valid values vary based on the service resource type:</p>
     * <ul>
     * <li>NLB: 100 to 50000.</li>
     * <li>ALB: 100 to 25000.</li>
     * <li>CLB: 100 to 10240. Default value: 3072.</li>
     * <li>GWLB: 100 to 25000.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3072</p>
     */
    @NameInMap("Bandwidth")
    public Integer bandwidth;

    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the token, but you must make sure that the token is unique among different requests. The token can contain only ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>0c593ea1-3bea-11e9-b96b-88e9fe637760</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform only a dry run, without performing the actual request. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: performs only a dry run. The system checks the request for potential issues, including missing parameter values, incorrect request syntax, and service limits. If the request fails the dry run, an error code is returned. If the request passes the dry run, the <code>DryRunOperation</code> error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): performs a dry run and performs the actual request. If the request passes the dry run, an HTTP 2xx status code is returned and the endpoint connection request is accepted.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The endpoint ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ep-hp33b2e43fays7s8****</p>
     */
    @NameInMap("EndpointId")
    public String endpointId;

    /**
     * <p>The region ID of the endpoint connection to accept.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to query the most recent region list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-huhehaote</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The endpoint service ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>epsrv-hp3vpx8yqxblby3i****</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    /**
     * <ul>
     * <li><p>Scalability: automatic scaling. In this pattern, the bandwidth settings for the endpoint connection do not take effect.</p>
     * </li>
     * <li><p>BandwidthLimit: supports settings a bandwidth limit for the endpoint connection. The bandwidth limit is the Bandwidth value.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>When the service resource is NLB, TrafficControlMode is set to Scalability by default. You can set it to BandwidthLimit and modify the Bandwidth value to set a bandwidth limit.</li>
     * <li>When the service resource is CLB, TrafficControlMode supports only BandwidthLimit, which indicates that the service consumer provides a default bandwidth limit for each endpoint.</li>
     * <li>When the service resource is GWLB, TrafficControlMode supports only Scalability.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>BandwidthLimit</p>
     */
    @NameInMap("TrafficControlMode")
    public String trafficControlMode;

    public static EnableVpcEndpointConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableVpcEndpointConnectionRequest self = new EnableVpcEndpointConnectionRequest();
        return TeaModel.build(map, self);
    }

    public EnableVpcEndpointConnectionRequest setBandwidth(Integer bandwidth) {
        this.bandwidth = bandwidth;
        return this;
    }
    public Integer getBandwidth() {
        return this.bandwidth;
    }

    public EnableVpcEndpointConnectionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public EnableVpcEndpointConnectionRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public EnableVpcEndpointConnectionRequest setEndpointId(String endpointId) {
        this.endpointId = endpointId;
        return this;
    }
    public String getEndpointId() {
        return this.endpointId;
    }

    public EnableVpcEndpointConnectionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public EnableVpcEndpointConnectionRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

    public EnableVpcEndpointConnectionRequest setTrafficControlMode(String trafficControlMode) {
        this.trafficControlMode = trafficControlMode;
        return this;
    }
    public String getTrafficControlMode() {
        return this.trafficControlMode;
    }

}
