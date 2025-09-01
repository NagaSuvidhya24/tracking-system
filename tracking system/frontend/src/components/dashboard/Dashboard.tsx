'use client'

import { useState } from 'react'
import { useAuthStore } from '@/stores/authStore'
import Sidebar from './Sidebar'
import Header from './Header'
import TicketList from './TicketList'
import CreateTicket from './CreateTicket'
import AdminPanel from './AdminPanel'

export default function Dashboard() {
  const { user } = useAuthStore()
  const [activeView, setActiveView] = useState('tickets')

  const renderContent = () => {
    switch (activeView) {
      case 'tickets':
        return <TicketList />
      case 'create':
        return <CreateTicket />
      case 'admin':
        return user?.role === 'ADMIN' ? <AdminPanel /> : <div>Access Denied</div>
      default:
        return <TicketList />
    }
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <Header />
      <div className="flex">
        <Sidebar activeView={activeView} onViewChange={setActiveView} />
        <main className="flex-1 p-6">
          {renderContent()}
        </main>
      </div>
    </div>
  )
} 