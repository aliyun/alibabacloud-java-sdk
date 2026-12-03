// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyClientConfSetupRequest extends TeaModel {
    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1766185894104675</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The client policy configuration specified by the user.</p>
     * <ul>
     * <li>cpu: the maximum CPU percentage of host resources occupied by the client.</li>
     * <li>mem: the maximum memory size of host resources occupied by the client.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;cpu&quot;: &quot;20&quot;
     * }</p>
     */
    @NameInMap("StrategyConfig")
    public String strategyConfig;

    /**
     * <p>The policy tag type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>machineResource</p>
     */
    @NameInMap("StrategyTag")
    public String strategyTag;

    /**
     * <p>The client policy tag value. Valid values:</p>
     * <ul>
     * <li>major</li>
     * <li>advanced</li>
     * <li>basic</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>major</p>
     */
    @NameInMap("StrategyTagValue")
    public String strategyTagValue;

    public static ModifyClientConfSetupRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyClientConfSetupRequest self = new ModifyClientConfSetupRequest();
        return TeaModel.build(map, self);
    }

    public ModifyClientConfSetupRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyClientConfSetupRequest setStrategyConfig(String strategyConfig) {
        this.strategyConfig = strategyConfig;
        return this;
    }
    public String getStrategyConfig() {
        return this.strategyConfig;
    }

    public ModifyClientConfSetupRequest setStrategyTag(String strategyTag) {
        this.strategyTag = strategyTag;
        return this;
    }
    public String getStrategyTag() {
        return this.strategyTag;
    }

    public ModifyClientConfSetupRequest setStrategyTagValue(String strategyTagValue) {
        this.strategyTagValue = strategyTagValue;
        return this;
    }
    public String getStrategyTagValue() {
        return this.strategyTagValue;
    }

}
