// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ExecStrategyRequest extends TeaModel {
    /**
     * <p>Specifies the action for this execution. Default value: <strong>exec</strong>. Valid values:</p>
     * <ul>
     * <li><strong>exec</strong>: execute</li>
     * <li><strong>terminate</strong>: stop</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>terminate</p>
     */
    @NameInMap("ExecAction")
    public String execAction;

    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The ID of the baseline check policy.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeStrategy~~">DescribeStrategy</a> operation to query the ID.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>215421</p>
     */
    @NameInMap("StrategyId")
    public Integer strategyId;

    public static ExecStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecStrategyRequest self = new ExecStrategyRequest();
        return TeaModel.build(map, self);
    }

    public ExecStrategyRequest setExecAction(String execAction) {
        this.execAction = execAction;
        return this;
    }
    public String getExecAction() {
        return this.execAction;
    }

    public ExecStrategyRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ExecStrategyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ExecStrategyRequest setStrategyId(Integer strategyId) {
        this.strategyId = strategyId;
        return this;
    }
    public Integer getStrategyId() {
        return this.strategyId;
    }

}
