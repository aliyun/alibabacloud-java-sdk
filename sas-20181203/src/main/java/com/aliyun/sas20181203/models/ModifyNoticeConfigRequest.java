// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyNoticeConfigRequest extends TeaModel {
    /**
     * <p>The notification configuration type. Default value: SMS, email, and internal message. Valid values:</p>
     * <ul>
     * <li><strong>cms</strong>: CloudMonitor push notification.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cms</p>
     */
    @NameInMap("BizType")
    public String bizType;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. Use different tokens for different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to only precheck the request. Valid values:</p>
     * <ul>
     * <li>true: Only prechecks the request without performing the actual operation.</li>
     * <li>false: Performs the actual operation.</li>
     * </ul>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The focus level. Separate multiple levels with commas.</p>
     * <p>When Project is <strong>yundun_soar_incident_generate</strong> or <strong>yundun_soar_incident_update</strong>, valid values:</p>
     * <ul>
     * <li><strong>CRITICAL</strong>: Critical.</li>
     * <li><strong>HIGH</strong>: High.</li>
     * <li><strong>MEDIUM</strong>: Medium.</li>
     * <li><strong>LOW</strong>: Low.</li>
     * <li><strong>INFO</strong>: Info.</li>
     * </ul>
     * <p>When Project is <strong>yundun_sas_antiransomware_task</strong>, valid values:</p>
     * <ul>
     * <li><strong>Success</strong>: Execution succeeded.</li>
     * <li><strong>Failed</strong>: Execution failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CRITICAL,HIGH</p>
     */
    @NameInMap("FocusLevel")
    public String focusLevel;

    /**
     * <h3>Project identity</h3>
     * <h4>When the BizType field is empty: Valid values</h4>
     * <ul>
     * <li><strong>yundun_security_Weekreport</strong>: Security weekly report (email only).</li>
     * <li><strong>sas_healthcheck</strong>: Baseline check.</li>
     * <li><strong>yundun_defennce_antiRansomware_overflow</strong>: Anti-ransomware storage quota exceeded.</li>
     * <li><strong>yundun_sas_cloudsiem_log</strong>: Threat analysis log quota exceeded reminder.</li>
     * <li><strong>sas_suspicious</strong>: Security alert.</li>
     * <li><strong>yundun_aegis_AV_true</strong>: Precision defense.</li>
     * <li><strong>yundun_sas_ak_leakage AccessKey</strong>: AccessKey leak intelligence.</li>
     * <li><strong>yundun_sas_config_alert</strong>: Cloud platform configuration check.</li>
     * <li><strong>yundun_sas_vul_Emergency</strong>: Emergency vulnerability intelligence.</li>
     * <li><strong>yundun_webguard_event</strong>: Web tamper-proofing.</li>
     * <li><strong>yundun_sas_cloud_native_firewall</strong>: Container firewall anomaly alert notification (email only).</li>
     * <li><strong>yundun_sas_cloud_native_firewall_Defense</strong>: Container firewall proactive defense notification (email only).</li>
     * <li><strong>yundun_IP_Blocking</strong>: Malicious IP blocking alerting notification.</li>
     * <li><strong>yundun_sas_anti_virus_config</strong>: Virus scan notification.</li>
     * <li><strong>yundun_sas_log</strong>: Log quota exceeded.</li>
     * <li><strong>yundun_honeypot_alarm</strong>: Cloud honeypot alerting.</li>
     * <li><strong>aliyun_rasp_alarm</strong>: Application protection alerting.</li>
     * <li><strong>yundun_soar_incident_generate</strong>: New security event.</li>
     * <li><strong>yundun_soar_incident_update</strong>: Updated security event.<blockquote>
     * <p><strong>yundun_security_Weekreport</strong> is used to send a weekly report to notify you of unhandled vulnerabilities.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <hr>
     * <h4>When the BizType field is cms: Valid values</h4>
     * <ul>
     * <li><strong>Vul_event</strong>: Vulnerability result details.</li>
     * <li><strong>Hc_summary</strong>: Baseline check result summary.</li>
     * <li><strong>Cspm_summary</strong>: Cloud Security Posture Management (CSPM) result summary.</li>
     * <li><strong>Vul_summary</strong>: Vulnerability result summary.</li>
     * <li><strong>Agentless_event</strong>: Agentless detection result details.</li>
     * <li><strong>Filedetect_event</strong>: Malicious file SDK result details.</li>
     * <li><strong>Rasp_event</strong>: Application protection result details.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>yundun_webguard_event</p>
     */
    @NameInMap("Project")
    public String project;

    /**
     * <p>The ID of the member account in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <h3>Notification methods</h3>
     * <h4>When BizType is empty</h4>
     * <ul>
     * <li>0: Disabled.</li>
     * <li>1: SMS notifications enabled.</li>
     * <li>2: Email notifications enabled.</li>
     * <li>4: Internal message notifications enabled.</li>
     * <li>3: SMS and email notifications enabled.</li>
     * <li>5: SMS and internal message notifications enabled.</li>
     * <li>6: Email and internal message notifications enabled.</li>
     * <li>7: SMS, email, and internal message notifications enabled.</li>
     * </ul>
     * <h4>When BizType is cms</h4>
     * <ul>
     * <li>0: cms push notifications disabled.</li>
     * <li>1: cms push notifications enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("Route")
    public Integer route;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>42.178.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <h3>Notification time limit</h3>
     * <h4>When the BizType field is empty: Valid values</h4>
     * <ul>
     * <li><strong>0</strong>: No limit.</li>
     * <li><strong>1</strong>: Send notifications between 08:00 and 22:00.</li>
     * </ul>
     * <h4>When the BizType field is cms: Description</h4>
     * <p>Specifies the push frequency limit in seconds. The minimum value is <strong>60</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TimeLimit")
    public Integer timeLimit;

    public static ModifyNoticeConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyNoticeConfigRequest self = new ModifyNoticeConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyNoticeConfigRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public ModifyNoticeConfigRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyNoticeConfigRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyNoticeConfigRequest setFocusLevel(String focusLevel) {
        this.focusLevel = focusLevel;
        return this;
    }
    public String getFocusLevel() {
        return this.focusLevel;
    }

    public ModifyNoticeConfigRequest setProject(String project) {
        this.project = project;
        return this;
    }
    public String getProject() {
        return this.project;
    }

    public ModifyNoticeConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyNoticeConfigRequest setRoute(Integer route) {
        this.route = route;
        return this;
    }
    public Integer getRoute() {
        return this.route;
    }

    public ModifyNoticeConfigRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public ModifyNoticeConfigRequest setTimeLimit(Integer timeLimit) {
        this.timeLimit = timeLimit;
        return this;
    }
    public Integer getTimeLimit() {
        return this.timeLimit;
    }

}
