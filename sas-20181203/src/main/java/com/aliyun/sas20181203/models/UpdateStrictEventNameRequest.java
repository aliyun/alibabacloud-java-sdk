// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateStrictEventNameRequest extends TeaModel {
    /**
     * <p>The list of strict mode alerts to be modified. This is a full list. Strict mode alerts not included in the list will be subjected to the opposite operation.</p>
     * <blockquote>
     * <h2>You can call the <a href="~~DescribeStrictEventName~~">DescribeStrictEventName</a> operation to obtain the list of all strict mode alerts.</h2>
     * </blockquote>
     */
    @NameInMap("EventNameList")
    public java.util.List<String> eventNameList;

    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The action operator for the rule. Valid values:</p>
     * <ul>
     * <li><em>on</em>: enables alerts.</li>
     * <li><em>off</em>: disables alerts.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("Operator")
    public String operator;

    /**
     * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1766185894104675</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static UpdateStrictEventNameRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateStrictEventNameRequest self = new UpdateStrictEventNameRequest();
        return TeaModel.build(map, self);
    }

    public UpdateStrictEventNameRequest setEventNameList(java.util.List<String> eventNameList) {
        this.eventNameList = eventNameList;
        return this;
    }
    public java.util.List<String> getEventNameList() {
        return this.eventNameList;
    }

    public UpdateStrictEventNameRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateStrictEventNameRequest setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public UpdateStrictEventNameRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
