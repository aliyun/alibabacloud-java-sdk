// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ReceiveFunctionTrialRewardByAliUidRequest extends TeaModel {
    /**
     * <p>The name of the trial feature. Valid values:</p>
     * <ul>
     * <li><strong>trail_honeypot_reward</strong>: cloud honeypot</li>
     * <li><strong>trail_file_detect_api_reward</strong>: malicious file detection SDK</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>trail_honeypot_reward</p>
     */
    @NameInMap("FunctionName")
    public String functionName;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ReceiveFunctionTrialRewardByAliUidRequest build(java.util.Map<String, ?> map) throws Exception {
        ReceiveFunctionTrialRewardByAliUidRequest self = new ReceiveFunctionTrialRewardByAliUidRequest();
        return TeaModel.build(map, self);
    }

    public ReceiveFunctionTrialRewardByAliUidRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }
    public String getFunctionName() {
        return this.functionName;
    }

    public ReceiveFunctionTrialRewardByAliUidRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ReceiveFunctionTrialRewardByAliUidRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
