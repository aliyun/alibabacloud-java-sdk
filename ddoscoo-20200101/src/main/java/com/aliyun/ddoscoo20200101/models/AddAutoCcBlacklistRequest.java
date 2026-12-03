// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class AddAutoCcBlacklistRequest extends TeaModel {
    /**
     * <p>The details of the IP addresses to be added to the blacklist. The value is a JSON string in the following format:</p>
     * <ul>
     * <li><strong>src</strong>: String. Required. The IP address to be added to the blacklist.<blockquote>
     * <p>You can manually add up to 2,000 IP addresses to the blacklist. Separate multiple IP addresses with spaces or line breaks.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;src&quot;:&quot;198.51.XX.XX&quot;},{&quot;src&quot;:&quot;198.52.XX.XX&quot;}]</p>
     */
    @NameInMap("Blacklist")
    public String blacklist;

    /**
     * <p>The expiration time of the blacklist. You can specify a custom value. Valid values: <strong>300</strong> to <strong>604800</strong>. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>300</p>
     */
    @NameInMap("ExpireTime")
    public Integer expireTime;

    /**
     * <p>The ID of the Anti-DDoS Pro or Anti-DDoS Premium instance.</p>
     * <blockquote>
     * <p>You can call the <strong>DescribeInstanceIds</strong> operation to query the IDs of all Anti-DDoS Pro or Anti-DDoS Premium instances.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ddoscoo-cn-mp91j1ao****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static AddAutoCcBlacklistRequest build(java.util.Map<String, ?> map) throws Exception {
        AddAutoCcBlacklistRequest self = new AddAutoCcBlacklistRequest();
        return TeaModel.build(map, self);
    }

    public AddAutoCcBlacklistRequest setBlacklist(String blacklist) {
        this.blacklist = blacklist;
        return this;
    }
    public String getBlacklist() {
        return this.blacklist;
    }

    public AddAutoCcBlacklistRequest setExpireTime(Integer expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Integer getExpireTime() {
        return this.expireTime;
    }

    public AddAutoCcBlacklistRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

}
