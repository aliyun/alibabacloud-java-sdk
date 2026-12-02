// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeRecoveryPlanResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The details of the recovery plan.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;groups&quot;: [
     *         {
     *             &quot;name&quot;: &quot;Group-1&quot;,
     *             &quot;id&quot;: &quot;Group-1&quot;,
     *             &quot;servers&quot;: [
     *                 {
     *                     &quot;name&quot;: &quot;sr-xxxxxxxxxxxxxxxxxx&quot;,
     *                     &quot;serverId&quot;: &quot;sr-xxxxxxxxxxxxxxxxxx&quot;,
     *                     &quot;testFailoverAction&quot;: {
     *                         &quot;eipAddressId&quot;: &quot;&quot;,
     *                         &quot;recoveryPostScriptContent&quot;: &quot;&quot;,
     *                         &quot;recoveryPostScriptType&quot;: &quot;POWERSHELL&quot;,
     *                         &quot;recoveryInstanceName&quot;: &quot;HDR_Recovery-sr-xxxxxxxxxxxxxxxxxx-tfo&quot;,
     *                         &quot;recoveryCpu&quot;: 2,
     *                         &quot;recoveryMemory&quot;: 4294967296,
     *                         &quot;recoveryUseEssd&quot;: false,
     *                         &quot;recoveryUseSsd&quot;: false,
     *                         &quot;recoveryReserveIp&quot;: false,
     *                         &quot;recoveryUseDhcp&quot;: true,
     *                         &quot;recoveryIpAddress&quot;: &quot;&quot;,
     *                         &quot;recoveryNetwork&quot;: &quot;vsw-xxxxxxxxxxxxxxxxxx&quot;
     *                     },
     *                     &quot;testCleanupAction&quot;: {},
     *                     &quot;changeRecoveryPointAction&quot;: {
     *                         &quot;eipAddressId&quot;: &quot;&quot;,
     *                         &quot;recoveryPostScriptContent&quot;: &quot;&quot;,
     *                         &quot;recoveryPostScriptType&quot;: &quot;POWERSHELL&quot;,
     *                         &quot;recoveryInstanceName&quot;: &quot;HDR_Recovery-sr-xxxxxxxxxxxxxxxxxx-cpr&quot;,
     *                         &quot;recoveryCpu&quot;: 2,
     *                         &quot;recoveryMemory&quot;: 4294967296,
     *                         &quot;recoveryUseEssd&quot;: false,
     *                         &quot;recoveryUseSsd&quot;: false,
     *                         &quot;recoveryReserveIp&quot;: false,
     *                         &quot;recoveryUseDhcp&quot;: true,
     *                         &quot;recoveryIpAddress&quot;: &quot;&quot;,
     *                         &quot;recoveryNetwork&quot;: &quot;vsw-xxxxxxxxxxxxxxxxxx&quot;
     *                     },
     *                     &quot;forcedFailoverAction&quot;: {
     *                         &quot;eipAddressId&quot;: &quot;&quot;,
     *                         &quot;recoveryPostScriptContent&quot;: &quot;&quot;,
     *                         &quot;recoveryPostScriptType&quot;: &quot;POWERSHELL&quot;,
     *                         &quot;recoveryInstanceName&quot;: &quot;HDR_Recovery-sr-xxxxxxxxxxxxxxxxxx-ffo&quot;,
     *                         &quot;recoveryCpu&quot;: 2,
     *                         &quot;recoveryMemory&quot;: 4294967296,
     *                         &quot;recoveryUseEssd&quot;: false,
     *                         &quot;recoveryUseSsd&quot;: false,
     *                         &quot;recoveryReserveIp&quot;: false,
     *                         &quot;recoveryUseDhcp&quot;: true,
     *                         &quot;recoveryIpAddress&quot;: &quot;&quot;,
     *                         &quot;recoveryNetwork&quot;: &quot;vsw-xxxxxxxxxxxxxxxxxx&quot;
     *                     }
     *                 }
     *             ]
     *         }
     *     ]
     * }</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The direction of the recovery plan. Valid value: <strong>forward</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>forward</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The returned message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The name of the recovery plan.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the recovery plan.</p>
     * 
     * <strong>example:</strong>
     * <p>rp-xxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("RecoveryPlanId")
    public String recoveryPlanId;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>6F3884EC-AECB-52EF-AFE3-BC13A9688DEB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the recovery plan. Valid values:</p>
     * <ul>
     * <li><strong>creating</strong>: Creating.</li>
     * <li><strong>updating</strong>: Updating.</li>
     * <li><strong>deleting</strong>: Deleting.</li>
     * <li><strong>failed</strong>: Failed.</li>
     * <li><strong>init</strong>: Initialized.</li>
     * <li><strong>running</strong>: Running.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>init</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeRecoveryPlanResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRecoveryPlanResponseBody self = new DescribeRecoveryPlanResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRecoveryPlanResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeRecoveryPlanResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public DescribeRecoveryPlanResponseBody setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public DescribeRecoveryPlanResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeRecoveryPlanResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeRecoveryPlanResponseBody setRecoveryPlanId(String recoveryPlanId) {
        this.recoveryPlanId = recoveryPlanId;
        return this;
    }
    public String getRecoveryPlanId() {
        return this.recoveryPlanId;
    }

    public DescribeRecoveryPlanResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeRecoveryPlanResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeRecoveryPlanResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
