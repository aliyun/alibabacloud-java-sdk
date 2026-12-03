// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAttackAnalysisDataRequest extends TeaModel {
    /**
     * <p>Specifies whether to perform Base64 encoding on <strong>client_url</strong> in the query results. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes</li>
     * <li><strong>false</strong>: no</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Base64")
    public String base64;

    /**
     * <p>The number of the page to return. Pages start from <strong>1</strong>.</p>
     * <blockquote>
     * <p>If you set Type to <strong>DETAILS</strong>, this parameter is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The filter conditions for attack events.</p>
     * <blockquote>
     * <p>Description of the crack_type field:</p>
     * <ul>
     * <li>3: MySQL brute-force attacks</li>
     * <li>4: FTP brute-force attacks</li>
     * <li>5: SSH brute-force attacks</li>
     * <li>6: RDP brute-force attacks</li>
     * <li>9: SQL Server brute-force attacks</li>
     * <li>101: Java Struts2 attack interception</li>
     * <li>102: Redis attack interception</li>
     * <li>103: AntSword WebShell communication</li>
     * <li>104: China Chopper WebShell communication</li>
     * <li>133: XISE WebShell communication</li>
     * <li>sqli: SQL injection</li>
     * <li>codei: code execution</li>
     * <li>xss: XSS attack</li>
     * <li>lfi: local file inclusion (LFI)</li>
     * <li>rfi: remote file inclusion (RFI)</li>
     * <li>webshell: web shell</li>
     * <li>upload: upload vulnerability</li>
     * <li>path: directory traversal</li>
     * <li>bypass: unauthorized access</li>
     * <li>csrf: CSRF</li>
     * <li>crlf: CRLF</li>
     * <li>other: other</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;crack_type&quot;:&quot;9&quot;}</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The timestamp when the attack ended. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1649040221</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The language of the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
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
     * <p>Settings for the paged query: the number of attack events to return on each paging page.</p>
     * <blockquote>
     * <p>If you set Type to <strong>DETAILS</strong>, this parameter is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The timestamp when the attack started. By default, the data of the last 7 days is queried. Unit: seconds.</p>
     * <blockquote>
     * <p>The start time can only be within the last 40 days.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1644027670</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The details of the attack analysis. Valid values:</p>
     * <ul>
     * <li><strong>TOTAL</strong>: the number of attacks</li>
     * <li><strong>TREND</strong>: the attack trend</li>
     * <li><strong>PIE_CHART</strong>: Attack Type Distribution</li>
     * <li><strong>SOURCE_TOP</strong>: the top 5 attack sources</li>
     * <li><strong>CLIENT_TOP</strong>: the top 5 attacked assets</li>
     * <li><strong>DETAILS</strong>: the list of attack details</li>
     * </ul>
     * <blockquote>
     * <p>If you set Type to <strong>DETAILS</strong>, the paging parameters are required.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DETAILS</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeAttackAnalysisDataRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAttackAnalysisDataRequest self = new DescribeAttackAnalysisDataRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAttackAnalysisDataRequest setBase64(String base64) {
        this.base64 = base64;
        return this;
    }
    public String getBase64() {
        return this.base64;
    }

    public DescribeAttackAnalysisDataRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeAttackAnalysisDataRequest setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public DescribeAttackAnalysisDataRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeAttackAnalysisDataRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeAttackAnalysisDataRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeAttackAnalysisDataRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public DescribeAttackAnalysisDataRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
