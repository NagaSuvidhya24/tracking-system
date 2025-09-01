'use client'

import { Tickets, Plus, Settings, Users } from 'lucide-react'
import { useAuthStore } from '@/stores/authStore'

interface SidebarProps {
  activeView: string
  onViewChange: (view: string) => void
}

export default function Sidebar({ activeView, onViewChange }: SidebarProps) {
  const { user } = useAuthStore()

  const menuItems = [
    {
      id: 'tickets',
      label: 'My Tickets',
      icon: Tickets,
      roles: ['USER', 'SUPPORT_AGENT', 'ADMIN'],
    },
    {
      id: 'create',
      label: 'Create Ticket',
      icon: Plus,
      roles: ['USER', 'SUPPORT_AGENT', 'ADMIN'],
    },
    {
      id: 'admin',
      label: 'Admin Panel',
      icon: Settings,
      roles: ['ADMIN'],
    },
  ]

  return (
    <aside className="w-64 bg-white shadow-sm border-r border-gray-200">
      <nav className="mt-8">
        <div className="px-4 space-y-2">
          {menuItems.map((item) => {
            if (!item.roles.includes(user?.role || 'USER')) {
              return null
            }

            const Icon = item.icon
            const isActive = activeView === item.id

            return (
              <button
                key={item.id}
                onClick={() => onViewChange(item.id)}
                className={`w-full flex items-center space-x-3 px-3 py-2 rounded-lg text-sm font-medium transition-colors duration-200 ${
                  isActive
                    ? 'bg-primary-100 text-primary-700'
                    : 'text-gray-600 hover:bg-gray-100 hover:text-gray-900'
                }`}
              >
                <Icon className="w-5 h-5" />
                <span>{item.label}</span>
              </button>
            )
          })}
        </div>
      </nav>
    </aside>
  )
} 