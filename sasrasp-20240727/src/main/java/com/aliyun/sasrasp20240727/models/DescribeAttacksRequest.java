// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeAttacksRequest extends TeaModel {
    /**
     * <p>The type of the agent to retrieve. Only sas is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>sas</p>
     */
    @NameInMap("AgentType")
    public String agentType;

    /**
     * <p>The application ID.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeSasApplications~~">DescribeSasApplications</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>67e283ee866f097cf07d****</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>The ID of the attacked host.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("AttackHostId")
    public String attackHostId;

    /**
     * <p>The attack type. Valid values:</p>
     * <ul>
     * <li>file_read: Arbitrary file read.</li>
     * <li>sql: SQL injection.</li>
     * <li>xxe: XML external entity (XXE) injection.</li>
     * <li>ssrf: Malicious outbound connection.</li>
     * <li>rce: Command execute.</li>
     * <li>file: Malicious file read and write.</li>
     * <li>thread_inject: Thread injection.</li>
     * <li>file_upload: Malicious file upload.</li>
     * <li>file_list: Folder traverse.</li>
     * <li>memory_shell: In-memory webshell injection.</li>
     * <li>jni: JNI injection.</li>
     * <li>dns: Malicious DNS query.</li>
     * <li>reflect: Malicious reflection invoke.</li>
     * <li>file_delete: Arbitrary file deletion.</li>
     * <li>jndi: JNDI injection.</li>
     * <li>read_object: Deserialize sequence attack.</li>
     * <li>dangerous_protocol: Dangerous protocol usage.</li>
     * <li>attach: Malicious attach.</li>
     * <li>expression: Expression injection.</li>
     * <li>engine: DPI engine injection.</li>
     * <li>beans: Malicious beans binding.</li>
     * <li>classloader: Malicious class loading.</li>
     * <li>jstl: JSTL arbitrary file inclusion.</li>
     * <li>callable: Callback function execute.</li>
     * <li>unserialize: Deserialize sequence.</li>
     * <li>include: Malicious file inclusion.</li>
     * <li>eval: Arbitrary code execute.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>sql</p>
     */
    @NameInMap("AttackType")
    public String attackType;

    /**
     * <p>The request URL.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://aliyun.com">http://aliyun.com</a></p>
     */
    @NameInMap("AttackUrl")
    public String attackUrl;

    /**
     * <p>The end time. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1737216000000</p>
     */
    @NameInMap("EndTimestamp")
    public Long endTimestamp;

    /**
     * <p>The handling status. Valid values:</p>
     * <ul>
     * <li>0: Unhandled.</li>
     * <li>1: Handled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("HandleStatus")
    public Integer handleStatus;

    /**
     * <p>The handling method. Valid values:</p>
     * <ul>
     * <li>monitor: Monitor.</li>
     * <li>block: Block.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>block</p>
     */
    @NameInMap("HandlerType")
    public String handlerType;

    /**
     * <p>The hostname.</p>
     * 
     * <strong>example:</strong>
     * <p>lshm-sec-waf-new-38</p>
     */
    @NameInMap("Hostname")
    public String hostname;

    /**
     * <p>The IP address in the alert event.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The language type of the request and response messages. Valid values:</p>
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
     * <p>The page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The process ID.</p>
     * 
     * <strong>example:</strong>
     * <p>10359</p>
     */
    @NameInMap("Pid")
    public String pid;

    /**
     * <p>The application language. Valid values:</p>
     * <ul>
     * <li>java: Java.</li>
     * <li>php: PHP.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>java</p>
     */
    @NameInMap("RaspType")
    public String raspType;

    /**
     * <p>The region. Only cn-hangzhou is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The IP address of the attacker.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("Remote")
    public String remote;

    /**
     * <p>The severity level of the attack. Valid values:</p>
     * <ul>
     * <li>low: Low.</li>
     * <li>medium: Medium.</li>
     * <li>high: High.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>high</p>
     */
    @NameInMap("Severity")
    public String severity;

    /**
     * <p>The start time. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1727281449756</p>
     */
    @NameInMap("StartTimestamp")
    public Long startTimestamp;

    /**
     * <p>The unionId (employee ID) of the creator.</p>
     * 
     * <strong>example:</strong>
     * <p>2d14556b77cf1bf7c696e010aaa*****</p>
     */
    @NameInMap("UnionId")
    public String unionId;

    public static DescribeAttacksRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAttacksRequest self = new DescribeAttacksRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAttacksRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public DescribeAttacksRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public DescribeAttacksRequest setAttackHostId(String attackHostId) {
        this.attackHostId = attackHostId;
        return this;
    }
    public String getAttackHostId() {
        return this.attackHostId;
    }

    public DescribeAttacksRequest setAttackType(String attackType) {
        this.attackType = attackType;
        return this;
    }
    public String getAttackType() {
        return this.attackType;
    }

    public DescribeAttacksRequest setAttackUrl(String attackUrl) {
        this.attackUrl = attackUrl;
        return this;
    }
    public String getAttackUrl() {
        return this.attackUrl;
    }

    public DescribeAttacksRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public DescribeAttacksRequest setHandleStatus(Integer handleStatus) {
        this.handleStatus = handleStatus;
        return this;
    }
    public Integer getHandleStatus() {
        return this.handleStatus;
    }

    public DescribeAttacksRequest setHandlerType(String handlerType) {
        this.handlerType = handlerType;
        return this;
    }
    public String getHandlerType() {
        return this.handlerType;
    }

    public DescribeAttacksRequest setHostname(String hostname) {
        this.hostname = hostname;
        return this;
    }
    public String getHostname() {
        return this.hostname;
    }

    public DescribeAttacksRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public DescribeAttacksRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeAttacksRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeAttacksRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeAttacksRequest setPid(String pid) {
        this.pid = pid;
        return this;
    }
    public String getPid() {
        return this.pid;
    }

    public DescribeAttacksRequest setRaspType(String raspType) {
        this.raspType = raspType;
        return this;
    }
    public String getRaspType() {
        return this.raspType;
    }

    public DescribeAttacksRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeAttacksRequest setRemote(String remote) {
        this.remote = remote;
        return this;
    }
    public String getRemote() {
        return this.remote;
    }

    public DescribeAttacksRequest setSeverity(String severity) {
        this.severity = severity;
        return this;
    }
    public String getSeverity() {
        return this.severity;
    }

    public DescribeAttacksRequest setStartTimestamp(Long startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public DescribeAttacksRequest setUnionId(String unionId) {
        this.unionId = unionId;
        return this;
    }
    public String getUnionId() {
        return this.unionId;
    }

}
