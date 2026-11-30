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
package fr.paris.lutece.plugins.modulenotifygrumappingmanager.web;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import fr.paris.lutece.plugins.modulenotifygrumappingmanager.business.NotifygruMappingManager;
import fr.paris.lutece.plugins.modulenotifygrumappingmanager.service.NotifygruMappingManagerService;
import fr.paris.lutece.test.LuteceTestCase;
import fr.paris.lutece.test.mocks.MockHttpServletRequest;
import fr.paris.lutece.util.ReferenceItem;
import fr.paris.lutece.util.ReferenceList;

/**
 * Modify page of a mapping whose provider is no longer offered (appointment form deactivated or deleted): the provider of
 * the mapping stays selectable and saving a page without position selects does not fail.
 */
public class NotifygruMappingManagerModifyTest extends LuteceTestCase
{
    /** Provider of a form no longer listed by the provider managers (none is deployed in the tests). */
    private static final String BEAN_KEY_NOT_OFFERED = "notifygru-appointment.appointmentProviderManager.424242";

    /**
     * The provider list of the modify page keeps the provider of the mapping even when it is no longer offered
     */
    @Test
    public void testProviderOfTheMappingKept( )
    {
        ReferenceList list = NotifygruMappingManagerService.getProviderListOfMapping( BEAN_KEY_NOT_OFFERED );

        assertEquals( 1, list.size( ) );
        ReferenceItem item = list.get( 0 );
        assertEquals( BEAN_KEY_NOT_OFFERED, item.getCode( ) );
    }

    /**
     * A submitted form without the position selects (none offered) gives the mapping position "none", not an error
     */
    @Test
    public void testPopulateWithoutPositions( )
    {
        MockHttpServletRequest request = new MockHttpServletRequest( );
        request.addParameter( "id", "12" );
        request.addParameter( "beankey", BEAN_KEY_NOT_OFFERED );
        request.addParameter( "demandetype", " DT-3 " );

        NotifygruMappingManagerJspBean bean = new NotifygruMappingManagerJspBean( );
        bean.populate( request );
        NotifygruMappingManager mapping = bean.getPopulatedMapping( );

        assertEquals( 12, mapping.getId( ) );
        assertEquals( BEAN_KEY_NOT_OFFERED, mapping.getBeanKey( ) );
        assertEquals( "DT-3", mapping.getDemandeTypeId( ) );
        assertEquals( NotifygruMappingManagerService.MAPPING_POSITION_NONE, mapping.getEmail( ) );
        assertEquals( NotifygruMappingManagerService.MAPPING_POSITION_NONE, mapping.getConnectionId( ) );
        assertEquals( NotifygruMappingManagerService.MAPPING_POSITION_NONE, mapping.getCustomerId( ) );
        assertEquals( NotifygruMappingManagerService.MAPPING_POSITION_NONE, mapping.getMobilePhoneNumber( ) );
        assertEquals( NotifygruMappingManagerService.MAPPING_POSITION_NONE, mapping.getFixedPhoneNumber( ) );
        assertEquals( NotifygruMappingManagerService.MAPPING_POSITION_NONE, mapping.getDemandReference( ) );
    }
}
