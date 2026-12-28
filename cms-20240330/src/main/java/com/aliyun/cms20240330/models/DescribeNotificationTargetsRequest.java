// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeNotificationTargetsRequest extends TeaModel {
    /**
     * <p>The channel address used to filter notification targets. When an address is provided, <code>channelType</code> must also be specified. Email channels use email addresses, SMS and call channels use phone numbers, and webhook channels use webhook URLs.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
     */
    @NameInMap("address")
    public String address;

    /**
     * <p>The channel type used to filter notification targets. If not specified, both contacts and webhooks are queried. Valid values: <code>EMAIL</code> (email), <code>SMS</code> (text message), <code>CALL</code> (phone call), <code>WEBHOOK</code> (custom webhook), <code>DINGTALK</code> (DingTalk chatbot), <code>FEISHU</code> (Lark chatbot), <code>WECHAT</code> (WeCom chatbot), and <code>SLACK</code> (Slack).</p>
     * 
     * <strong>example:</strong>
     * <p>EMAIL</p>
     */
    @NameInMap("channelType")
    public String channelType;

    /**
     * <p>The maximum number of notification targets to return. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The name used for fuzzy matching of notification targets. If both <code>name</code> and <code>address</code> are specified, the results must meet both filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>Operations</p>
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
