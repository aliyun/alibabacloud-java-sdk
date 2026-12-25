// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddosbgp20180720.models;

import com.aliyun.tea.*;

public class MoveIpRequest extends TeaModel {
    /**
     * <p>The ID of the destination Anti-DDoS Origin instance.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/118698.html">DescribeInstanceList</a> to query the IDs of all Anti-DDoS Origin instances.</p>
     * </blockquote>
     * <p>This parameter is required. If you do not specify this parameter, the operation returns the HTTP 400 error code <code>DDosBgp.CheckError.InvalidInstanceId</code> and the error message <code>instanceId must not be null</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>ddos_originpre_public_cn-***</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The list of IP addresses to migrate to the Anti-DDoS Origin instance for protection. The value is a string in JSON array format. Each element in the JSON array is a struct that contains the following fields:</p>
     * <ul>
     * <li><p><strong>ip</strong>: String. Required. The IP address to add.</p>
     * </li>
     * <li><p><strong>member_uid</strong>: String. Optional. The member account to which the asset belongs. This field is required only when you add an asset under a member account. Example: [{&quot;ip&quot;:&quot;121.41.XX.XX&quot;,&quot;member_uid&quot;:&quot;120100811162****&quot;}]</p>
     * </li>
     * </ul>
     * <p>You must specify this parameter when you call the operation. If you do not specify this parameter, the operation returns the HTTP 400 error code <code>DDosBgp.CheckError.EmptyIp</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;ip&quot;:&quot;121.41.XX.XX&quot;},{&quot;ip&quot;:&quot;121.42.XX.XX&quot;}]</p>
     */
    @NameInMap("IpList")
    public String ipList;

    /**
     * <p>The region ID of the Anti-DDoS Origin instance.</p>
     * <blockquote>
     * <p>You can call DescribeRegions to query all regions supported by Anti-DDoS Origin.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the source Anti-DDoS Origin instance.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/118698.html">DescribeInstanceList</a> to query the IDs of all Anti-DDoS Origin instances.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ddos_originpre_public_cn-***</p>
     */
    @NameInMap("SourceInstanceId")
    public String sourceInstanceId;

    public static MoveIpRequest build(java.util.Map<String, ?> map) throws Exception {
        MoveIpRequest self = new MoveIpRequest();
        return TeaModel.build(map, self);
    }

    public MoveIpRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public MoveIpRequest setIpList(String ipList) {
        this.ipList = ipList;
        return this;
    }
    public String getIpList() {
        return this.ipList;
    }

    public MoveIpRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public MoveIpRequest setSourceInstanceId(String sourceInstanceId) {
        this.sourceInstanceId = sourceInstanceId;
        return this;
    }
    public String getSourceInstanceId() {
        return this.sourceInstanceId;
    }

}
