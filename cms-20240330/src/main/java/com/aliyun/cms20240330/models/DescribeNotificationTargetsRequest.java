// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeNotificationTargetsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
     */
    @NameInMap("address")
    public String address;

    /**
     * <strong>example:</strong>
     * <p>EMAIL</p>
     */
    @NameInMap("channelType")
    public String channelType;

    /**
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <strong>example:</strong>
     * <p>运维</p>
     */
    @NameInMap("name")
    public String name;

    public static DescribeNotificationTargetsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationTargetsRequest self = new DescribeNotificationTargetsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationTargetsRequest setAddress(String address) {
        this.address = address;
        return this;
    }
    public String getAddress() {
        return this.address;
    }

    public DescribeNotificationTargetsRequest setChannelType(String channelType) {
        this.channelType = channelType;
        return this;
    }
    public String getChannelType() {
        return this.channelType;
    }

    public DescribeNotificationTargetsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeNotificationTargetsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
