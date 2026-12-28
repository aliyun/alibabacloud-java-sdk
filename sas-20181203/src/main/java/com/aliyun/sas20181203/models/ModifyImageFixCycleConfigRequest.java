// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyImageFixCycleConfigRequest extends TeaModel {
    /**
     * <p>The scheduled fix cycle. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("ImageFixCycle")
    public Integer imageFixCycle;

    /**
     * <p>The scheduled image fix switch.</p>
     * <ul>
     * <li><strong>on</strong>: Enabled.</li>
     * <li><strong>off</strong>: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("ImageFixSwitch")
    public String imageFixSwitch;

    /**
     * <p>The scope of scheduled image fixes. This parameter is in JSON format and includes the following fields:</p>
     * <ul>
     * <li><strong>type</strong>: The target type. Fixed value: repo.</li>
     * <li><strong>target</strong>: The target content. Format: namespace/image repository.</li>
     * </ul>
     * <p>This parameter is required when ImageFixSwitch is set to on. If this parameter is not provided, the service returns HTTP 400, error code -101, and the error message &quot;illegal parameter, param is fixTarget&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;repo&quot;,&quot;target&quot;:[&quot;cdp-uat/zentao&quot;,&quot;qa-dac/yyuan9&quot;,&quot;cafdms-qa/xxl-job-admin&quot;]}</p>
     */
    @NameInMap("ImageFixTarget")
    public String imageFixTarget;

    /**
     * <p>The time range during which the image was modified. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("ImageTimeRange")
    public Integer imageTimeRange;

    /**
     * <p>The ID of the resource folder member account (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ModifyImageFixCycleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyImageFixCycleConfigRequest self = new ModifyImageFixCycleConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyImageFixCycleConfigRequest setImageFixCycle(Integer imageFixCycle) {
        this.imageFixCycle = imageFixCycle;
        return this;
    }
    public Integer getImageFixCycle() {
        return this.imageFixCycle;
    }

    public ModifyImageFixCycleConfigRequest setImageFixSwitch(String imageFixSwitch) {
        this.imageFixSwitch = imageFixSwitch;
        return this;
    }
    public String getImageFixSwitch() {
        return this.imageFixSwitch;
    }

    public ModifyImageFixCycleConfigRequest setImageFixTarget(String imageFixTarget) {
        this.imageFixTarget = imageFixTarget;
        return this;
    }
    public String getImageFixTarget() {
        return this.imageFixTarget;
    }

    public ModifyImageFixCycleConfigRequest setImageTimeRange(Integer imageTimeRange) {
        this.imageTimeRange = imageTimeRange;
        return this;
    }
    public Integer getImageTimeRange() {
        return this.imageTimeRange;
    }

    public ModifyImageFixCycleConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
