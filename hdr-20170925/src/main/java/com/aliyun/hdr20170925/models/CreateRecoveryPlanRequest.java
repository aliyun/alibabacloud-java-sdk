// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateRecoveryPlanRequest extends TeaModel {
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
     * <p>The name of the recovery plan.</p>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The site pair ID.</p>
     * 
     * <strong>example:</strong>
     * <p>s-xxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static CreateRecoveryPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRecoveryPlanRequest self = new CreateRecoveryPlanRequest();
        return TeaModel.build(map, self);
    }

    public CreateRecoveryPlanRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CreateRecoveryPlanRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public CreateRecoveryPlanRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateRecoveryPlanRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
