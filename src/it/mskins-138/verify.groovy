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

def page = { String name -> new File( basedir, "target/site/" + name ).text }

// a page that is not listed keeps the side menu and the narrower content column
assert page( "index.html" ).contains( 'id="leftColumn"' )
assert page( "index.html" ).contains( '<main id="bodyColumn" class="span10">' )

// listed pages go without the side menu and their content takes the full width
assert !page( "skipped.html" ).contains( 'id="leftColumn"' )
assert page( "skipped.html" ).contains( '<main id="bodyColumn">' )

// a page in a subdirectory is named by its path from the site root, and the list may hold spaces
assert !page( "guide/overview.html" ).contains( 'id="leftColumn"' )
