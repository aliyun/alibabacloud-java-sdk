// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetLogsRequest extends TeaModel {
    /**
     * <p>Specifies whether to page forward or backward in a scan or phrase query.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("forward")
    public Boolean forward;

    /**
     * <p>The start time of the query. This time refers to the log time specified when the log data is written.</p>
     * <p>The time range defined by the from and to request parameters follows the left-closed and right-open principle, which means the time range includes the start time but excludes the end time. If the values of from and to are the same, the time range is invalid, and the function directly returns an error.
     * The time is in the UNIX timestamp format, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1627268185</p>
     */
    @NameInMap("from")
    public Integer from;

    /**
     * <p>Specifies whether to enable highlighting.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("highlight")
    public Boolean highlight;

    /**
     * <p>Specifies whether to enable nanosecond-level ordering.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("isAccurate")
    public Boolean isAccurate;

    /**
     * <p>The maximum number of logs to return. This parameter is valid only when the query parameter is a query statement. Minimum value: 0. Maximum value: 100. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("line")
    public Long line;

    /**
     * <p>The starting line of the query. This parameter is valid only when the query parameter is a query statement. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("offset")
    public Long offset;

    /**
     * <p>Specifies whether to enable Dedicated SQL. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("powerSql")
    public Boolean powerSql;

    /**
     * <p>The query statement or analytic statement. For more information, see Query overview and Analysis overview.</p>
     * <p>Add <code>set session parallel_sql=true;</code> to the analytic statement in the query parameter to use Dedicated SQL. Example: <code>* | set session parallel_sql=true; select count(*) as pv</code>.</p>
     * <p>Note: When the query parameter contains an analytic statement (SQL statement), the line and offset parameters of this operation are invalid. Set them to 0 and use the LIMIT syntax in the SQL statement for pagination. For more information, see Pagination of query and analysis results.</p>
     * 
     * <strong>example:</strong>
     * <p>status: 401 | SELECT remote_addr,COUNT(*) as pv GROUP by remote_addr ORDER by pv desc limit 5</p>
     */
    @NameInMap("query")
    public String query;

    /**
     * <p>Specifies whether to return logs in descending order of log UNIX timestamps. The precision is accurate to the minute.</p>
     * <p>true: Returns logs in descending order of log UNIX timestamps.
     * false (default): Returns logs in ascending order of log UNIX timestamps.
     * Note
     * When the query parameter is a query statement, the reverse parameter is valid and specifies the sorting of the returned logs.
     * When the query parameter is a query and analytic statement, the reverse parameter is invalid. The sorting is specified by the ORDER BY syntax in the SQL analytic statement. If ORDER BY is set to ASC (default), the sorting is ascending. If ORDER BY is set to DESC, the sorting is descending.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("reverse")
    public Boolean reverse;

    /**
     * <p>The query parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>mode=scan</p>
     */
    @NameInMap("session")
    public String session;

    /**
     * <p>The end time of the query. This time refers to the log time specified when the log data is written.</p>
     * <p>The time range defined by the from and to request parameters follows the left-closed and right-open principle, which means the time range includes the start time but excludes the end time. If the values of from and to are the same, the time range is invalid, and the function directly returns an error.
     * The time is in the UNIX timestamp format, which indicates the number of seconds that have elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1627268185</p>
     */
    @NameInMap("to")
    public Integer to;

    /**
     * <p>The log topic.</p>
     * 
     * <strong>example:</strong>
     * <p>topic</p>
     */
    @NameInMap("topic")
    public String topic;

    public static GetLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLogsRequest self = new GetLogsRequest();
        return TeaModel.build(map, self);
    }

    public GetLogsRequest setForward(Boolean forward) {
        this.forward = forward;
        return this;
    }
    public Boolean getForward() {
        return this.forward;
    }

    public GetLogsRequest setFrom(Integer from) {
        this.from = from;
        return this;
    }
    public Integer getFrom() {
        return this.from;
    }

    public GetLogsRequest setHighlight(Boolean highlight) {
        this.highlight = highlight;
        return this;
    }
    public Boolean getHighlight() {
        return this.highlight;
    }

    public GetLogsRequest setIsAccurate(Boolean isAccurate) {
        this.isAccurate = isAccurate;
        return this;
    }
    public Boolean getIsAccurate() {
        return this.isAccurate;
    }

    public GetLogsRequest setLine(Long line) {
        this.line = line;
        return this;
    }
    public Long getLine() {
        return this.line;
    }

    public GetLogsRequest setOffset(Long offset) {
        this.offset = offset;
        return this;
    }
    public Long getOffset() {
        return this.offset;
    }

    public GetLogsRequest setPowerSql(Boolean powerSql) {
        this.powerSql = powerSql;
        return this;
    }
    public Boolean getPowerSql() {
        return this.powerSql;
    }

    public GetLogsRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public GetLogsRequest setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetLogsRequest setSession(String session) {
        this.session = session;
        return this;
    }
    public String getSession() {
        return this.session;
    }

    public GetLogsRequest setTo(Integer to) {
        this.to = to;
        return this;
    }
    public Integer getTo() {
        return this.to;
    }

    public GetLogsRequest setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

}
