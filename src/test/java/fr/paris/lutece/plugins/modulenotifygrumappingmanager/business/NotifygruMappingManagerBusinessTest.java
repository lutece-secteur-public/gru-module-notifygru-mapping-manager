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

package fr.paris.lutece.plugins.modulenotifygrumappingmanager.business;

import fr.paris.lutece.test.LuteceTestCase;

public class NotifygruMappingManagerBusinessTest extends LuteceTestCase
{
    private static final String BEANKEY1 = "BeanKey1";
    private static final String BEANKEY2 = "BeanKey2";
    private static final int MOBILEPHONENUMBER1 = 1;
    private static final int MOBILEPHONENUMBER2 = 2;
    private static final int FIXEDPHONENUMBER1 = 1;
    private static final int FIXEDPHONENUMBER2 = 2;
    private static final int EMAIL1 = 1;
    private static final int EMAIL2 = 2;
    private static final String DEMANDETYPE1 = "DemandeType1";
    private static final String DEMANDETYPE2 = "DemandeType2";

    public void testBusiness( )
    {
        // Initialize an object
        NotifygruMappingManager notifygruMappingManager = new NotifygruMappingManager( );
        notifygruMappingManager.setBeanKey( BEANKEY1 );
        notifygruMappingManager.setMobilePhoneNumber( MOBILEPHONENUMBER1 );
        notifygruMappingManager.setFixedPhoneNumber( FIXEDPHONENUMBER1 );
        notifygruMappingManager.setEmail( EMAIL1 );
        notifygruMappingManager.setDemandeTypeId( DEMANDETYPE1 );

        // Create test
        NotifygruMappingManagerHome.create( notifygruMappingManager );
        NotifygruMappingManager notifygruMappingManagerStored = NotifygruMappingManagerHome.findByPrimaryKey( notifygruMappingManager.getId( ) );
        assertEquals( notifygruMappingManagerStored.getBeanKey( ), notifygruMappingManager.getBeanKey( ) );
        assertEquals( notifygruMappingManagerStored.getMobilePhoneNumber( ), notifygruMappingManager.getMobilePhoneNumber( ) );
        assertEquals( notifygruMappingManagerStored.getFixedPhoneNumber( ), notifygruMappingManager.getFixedPhoneNumber( ) );
        assertEquals( notifygruMappingManagerStored.getEmail( ), notifygruMappingManager.getEmail( ) );
        assertEquals( notifygruMappingManagerStored.getDemandeTypeId( ), notifygruMappingManager.getDemandeTypeId( ) );

        // Update test
        notifygruMappingManager.setBeanKey( BEANKEY2 );
        notifygruMappingManager.setMobilePhoneNumber( MOBILEPHONENUMBER2 );
        notifygruMappingManager.setFixedPhoneNumber( FIXEDPHONENUMBER2 );
        notifygruMappingManager.setEmail( EMAIL2 );
        notifygruMappingManager.setDemandeTypeId( DEMANDETYPE2 );
        NotifygruMappingManagerHome.update( notifygruMappingManager );
        notifygruMappingManagerStored = NotifygruMappingManagerHome.findByPrimaryKey( notifygruMappingManager.getId( ) );
        assertEquals( notifygruMappingManagerStored.getBeanKey( ), notifygruMappingManager.getBeanKey( ) );
        assertEquals( notifygruMappingManagerStored.getMobilePhoneNumber( ), notifygruMappingManager.getMobilePhoneNumber( ) );
        assertEquals( notifygruMappingManagerStored.getFixedPhoneNumber( ), notifygruMappingManager.getFixedPhoneNumber( ) );
        assertEquals( notifygruMappingManagerStored.getEmail( ), notifygruMappingManager.getEmail( ) );
        assertEquals( notifygruMappingManagerStored.getDemandeTypeId( ), notifygruMappingManager.getDemandeTypeId( ) );

        // List test
        NotifygruMappingManagerHome.getNotifygruMappingManagersList( );

        // Delete test
        NotifygruMappingManagerHome.remove( notifygruMappingManager.getId( ) );
        notifygruMappingManagerStored = NotifygruMappingManagerHome.findByPrimaryKey( notifygruMappingManager.getId( ) );
        assertNull( notifygruMappingManagerStored );

    }

}
