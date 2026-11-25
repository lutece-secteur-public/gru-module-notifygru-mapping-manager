/*
 * Copyright (c) 2002-2025, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.modulenotifygrumappingmanager.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

import fr.paris.lutece.api.user.User;
import fr.paris.lutece.plugins.workflowcore.business.resource.ResourceHistory;
import fr.paris.lutece.plugins.workflowcore.service.provider.IProvider;
import fr.paris.lutece.plugins.workflowcore.service.provider.ProviderDescription;
import fr.paris.lutece.plugins.workflowcore.service.task.ITask;
import fr.paris.lutece.portal.business.user.AdminUser;
import fr.paris.lutece.util.ReferenceList;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Providers offered by the mapping manager: only those the provider manager authorizes for the administrator
 */
public class NotifygruMappingManagerProviderAuthorizationTest
{
    /** Manager of providers "1" and "2"; "2" is refused to every administrator */
    private static final class FakeManager implements IProviderManagerWithMapping
    {
        @Override
        public Collection<ProviderDescription> getAllProviderDescriptions( )
        {
            return List.of( new ProviderDescription( "1", "Form 1" ), new ProviderDescription( "2", "Form 2" ) );
        }

        @Override
        public ReferenceList getMappingPropertiesForProvider( String strProviderId )
        {
            return new ReferenceList( );
        }

        @Override
        public boolean isAuthorized( String strProviderId, User user )
        {
            return !"2".equals( strProviderId );
        }

        @Override
        public Collection<ProviderDescription> getAllProviderDescriptions( ITask task )
        {
            return getAllProviderDescriptions( );
        }

        @Override
        public ProviderDescription getProviderDescription( String strProviderId )
        {
            return null;
        }

        @Override
        public IProvider createProvider( String strProviderId, ResourceHistory resourceHistory, HttpServletRequest request )
        {
            return null;
        }

        @Override
        public String getId( )
        {
            return "fake";
        }
    }

    private static List<String> names( ReferenceList list )
    {
        return list.stream( ).map( item -> item.getName( ) ).collect( Collectors.toList( ) );
    }

    @Test
    public void testOnlyAuthorizedProvidersOffered( )
    {
        assertEquals( List.of( "Form 1" ), names( NotifygruMappingManagerService.buildListProvider( List.of( new FakeManager( ) ), new AdminUser( ) ) ) );
    }

    @Test
    public void testEveryProviderWithoutUser( )
    {
        assertEquals( List.of( "Form 1", "Form 2" ), names( NotifygruMappingManagerService.buildListProvider( List.of( new FakeManager( ) ), null ) ) );
    }
}
