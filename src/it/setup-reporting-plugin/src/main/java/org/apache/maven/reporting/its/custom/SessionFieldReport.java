package org.apache.maven.reporting.its.custom;

/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

import java.util.Locale;

import org.apache.maven.execution.MavenSession;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.reporting.AbstractMavenReport;
import org.apache.maven.reporting.MavenReportException;

/**
 * Declares its own {@code mavenSession} field, as some report plugins did before the base class had one.
 */
@Mojo( name = "session-field" )
public class SessionFieldReport
    extends AbstractMavenReport
{
    @Parameter( defaultValue = "${session}", readonly = true, required = true )
    protected MavenSession mavenSession;

    /**
     * @deprecated use {@link #getOutputPath()} instead
     */
    @Deprecated
    public String getOutputName()
    {
        return getOutputPath();
    }

    public String getOutputPath()
    {
        return "session-field-report";
    }

    public String getName( Locale locale )
    {
        return "Session Field Report";
    }

    public String getDescription( Locale locale )
    {
        return "Report that declares its own mavenSession field";
    }

    @Override
    protected void executeReport( Locale locale )
        throws MavenReportException
    {
        getSink().body();
        getSink().text( "Session Field Report content, session " + ( mavenSession != null ? "set" : "unset" ) + "." );
        getSink().body_();
    }
}
