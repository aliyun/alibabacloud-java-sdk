// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class DescribePlaybooksRequest extends TeaModel {
    /**
     * <p>The status of the playbook. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Enabled.</li>
     * <li><strong>0</strong>: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Active")
    public Integer active;

    /**
     * <p>The end time of the query. Format: 13-digit timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1683858064361</p>
     */
    @NameInMap("EndMillis")
    public Long endMillis;

    /**
     * <p>The language type of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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
     * <p>The name of the playbook.</p>
     * 
     * <strong>example:</strong>
     * <p>demo_playbook</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The sort order. Default value: <strong>desc</strong>. Valid values:</p>
     * <ul>
     * <li><strong>desc</strong>: descending order.</li>
     * <li><strong>asc</strong>: ascending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("Order")
    public String order;

    /**
     * <p>The type of the playbook. Valid values:</p>
     * <ul>
     * <li><strong>preset</strong>: predefined playbook.</li>
     * <li><strong>user</strong>: custom playbook.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("OwnType")
    public String ownType;

    /**
     * <p>The page number from which to start displaying query results. Default value: 1, which indicates that results are displayed starting from page 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The maximum number of entries per page in a paginated query. The default number of entries per page is 20. If the PageSize parameter is left empty, 10 entries are returned by default.</p>
     * <blockquote>
     * <p>Do not leave PageSize empty.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The playbook trigger type. Default value: <strong>query all</strong>. Valid values:</p>
     * <ul>
     * <li><strong>template-incident</strong>: security incident.</li>
     * <li><strong>template-ip</strong>: IP entity.</li>
     * <li><strong>template-file</strong>: file entity.</li>
     * <li><strong>template-process</strong>: process entity.</li>
     * <li><strong>template-alert</strong>: security alert.</li>
     * <li><strong>template-domain</strong>: domain entity.</li>
     * <li><strong>template-container</strong>: container entity.</li>
     * <li><strong>template-host</strong>: host entity.</li>
     * <li><strong>template-custom</strong>: custom.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>template-alert</p>
     */
    @NameInMap("ParamTypes")
    public String paramTypes;

    /**
     * <p>The UUID of the playbook.</p>
     * <blockquote>
     * <p>You can call the <a href="~~CreatePlaybook~~">CreatePlaybook</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>8baa6cff-319e-4ede-97bc-1xxxxxx</p>
     */
    @NameInMap("PlaybookUuid")
    public String playbookUuid;

    /**
     * <p>The collection of playbook UUIDs. A maximum of 100 UUIDs are supported. Separate multiple UUIDs with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>8baa6cff-319e-4ede-97bc-1xxxxxx,8rrt6cff-319e-4ede-97bc-1xxxxxx</p>
     */
    @NameInMap("PlaybookUuids")
    public String playbookUuids;

    /**
     * <p>The sorting basis. Default value: <strong>1</strong>. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: last modified time.</li>
     * <li><strong>2</strong>: last execution time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Sort")
    public Integer sort;

    /**
     * <p>The start time of the query. Format: 13-digit timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1683526277415</p>
     */
    @NameInMap("StartMillis")
    public Long startMillis;

    public static DescribePlaybooksRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePlaybooksRequest self = new DescribePlaybooksRequest();
        return TeaModel.build(map, self);
    }

    public DescribePlaybooksRequest setActive(Integer active) {
        this.active = active;
        return this;
    }
    public Integer getActive() {
        return this.active;
    }

    public DescribePlaybooksRequest setEndMillis(Long endMillis) {
        this.endMillis = endMillis;
        return this;
    }
    public Long getEndMillis() {
        return this.endMillis;
    }

    public DescribePlaybooksRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribePlaybooksRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribePlaybooksRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

    public DescribePlaybooksRequest setOwnType(String ownType) {
        this.ownType = ownType;
        return this;
    }
    public String getOwnType() {
        return this.ownType;
    }

    public DescribePlaybooksRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePlaybooksRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribePlaybooksRequest setParamTypes(String paramTypes) {
        this.paramTypes = paramTypes;
        return this;
    }
    public String getParamTypes() {
        return this.paramTypes;
    }

    public DescribePlaybooksRequest setPlaybookUuid(String playbookUuid) {
        this.playbookUuid = playbookUuid;
        return this;
    }
    public String getPlaybookUuid() {
        return this.playbookUuid;
    }

    public DescribePlaybooksRequest setPlaybookUuids(String playbookUuids) {
        this.playbookUuids = playbookUuids;
        return this;
    }
    public String getPlaybookUuids() {
        return this.playbookUuids;
    }

    public DescribePlaybooksRequest setSort(Integer sort) {
        this.sort = sort;
        return this;
    }
    public Integer getSort() {
        return this.sort;
    }

    public DescribePlaybooksRequest setStartMillis(Long startMillis) {
        this.startMillis = startMillis;
        return this;
    }
    public Long getStartMillis() {
        return this.startMillis;
    }

}
