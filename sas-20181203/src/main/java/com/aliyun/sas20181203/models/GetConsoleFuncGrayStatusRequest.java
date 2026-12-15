// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetConsoleFuncGrayStatusRequest extends TeaModel {
    /**
     * <p>The name of the feature module.</p>
     * 
     * <strong>example:</strong>
     * <p>vpcConsoleSwitch</p>
     */
    @NameInMap("Condition")
    public String condition;

    /**
     * <p>Specifies the language of the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetConsoleFuncGrayStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        GetConsoleFuncGrayStatusRequest self = new GetConsoleFuncGrayStatusRequest();
        return TeaModel.build(map, self);
    }

    public GetConsoleFuncGrayStatusRequest setCondition(String condition) {
        this.condition = condition;
        return this;
    }
    public String getCondition() {
        return this.condition;
    }

    public GetConsoleFuncGrayStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetConsoleFuncGrayStatusRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
